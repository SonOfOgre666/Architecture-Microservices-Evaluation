package ma.projet.service;

import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommande;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class CommandeService implements IDao<Commande> {
    
    @Override
    public boolean create(Commande commande) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(commande);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean update(Commande commande) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(commande);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean delete(Commande commande) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(commande);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public Commande findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Commande.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Commande> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Commande", Commande.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher les produits commandés entre deux dates
     */
    public List<Produit> findProduitsCommandesEntreDates(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery(
                "SELECT DISTINCT lc.produit FROM LigneCommande lc " +
                "WHERE lc.commande.date BETWEEN :dateDebut AND :dateFin", Produit.class);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher les produits commandés dans une commande donnée
     */
    public void afficherProduitsCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Commande commande = session.get(Commande.class, commandeId);
            if (commande != null) {
                System.out.println("Commande : " + commande.getId() + 
                    "     Date : " + new java.text.SimpleDateFormat("dd MMMM yyyy").format(commande.getDate()));
                System.out.println("Liste des produits :");
                System.out.println("Référence\tPrix\tQuantité");
                
                Query<LigneCommande> query = session.createQuery(
                    "FROM LigneCommande lc WHERE lc.commande.id = :commandeId", LigneCommande.class);
                query.setParameter("commandeId", commandeId);
                
                List<LigneCommande> lignes = query.list();
                for (LigneCommande ligne : lignes) {
                    System.out.println(ligne.getProduit().getReference() + "\t\t" +
                        ligne.getProduit().getPrix() + " DH\t" +
                        ligne.getQuantite());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
