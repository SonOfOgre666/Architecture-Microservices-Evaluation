package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.text.SimpleDateFormat;
import java.util.List;

public class ProjetService implements IDao<Projet> {
    
    @Override
    public boolean create(Projet projet) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(projet);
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
    public boolean update(Projet projet) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(projet);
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
    public boolean delete(Projet projet) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(projet);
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
    public Projet findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Projet.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Projet> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Projet", Projet.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher la liste des tâches planifiées pour un projet
     */
    public List<Tache> findTachesPlanifieesParProjet(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Tache> query = session.createQuery(
                "FROM Tache t WHERE t.projet.id = :projetId", Tache.class);
            query.setParameter("projetId", projetId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher les tâches réalisées avec les dates réelles pour un projet
     */
    public void afficherTachesReellesParProjet(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Projet projet = session.get(Projet.class, projetId);
            if (projet != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                System.out.println("Projet : " + projet.getId() + 
                    "      Nom : " + projet.getNom() + 
                    "     Date début : " + sdf.format(projet.getDateDebut()));
                System.out.println("Liste des tâches:");
                System.out.println("Num\tNom\t\t\tDate Début Réelle\tDate Fin Réelle");
                
                Query<EmployeTache> query = session.createQuery(
                    "SELECT et FROM EmployeTache et WHERE et.tache.projet.id = :projetId", 
                    EmployeTache.class);
                query.setParameter("projetId", projetId);
                
                List<EmployeTache> employeTaches = query.list();
                for (EmployeTache et : employeTaches) {
                    System.out.println(et.getTache().getId() + "\t" +
                        et.getTache().getNom() + "\t\t" +
                        (et.getDateDebutReelle() != null ? sdf.format(et.getDateDebutReelle()) : "N/A") + "\t\t" +
                        (et.getDateFinReelle() != null ? sdf.format(et.getDateFinReelle()) : "N/A"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
