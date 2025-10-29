package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import javax.persistence.criteria.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class HommeService implements IDao<Homme> {
    
    @Override
    public boolean create(Homme homme) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(homme);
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
    public boolean update(Homme homme) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(homme);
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
    public boolean delete(Homme homme) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(homme);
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
    public Homme findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Homme.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Homme> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Homme", Homme.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher les épouses d'un homme entre deux dates
     */
    public List<Femme> findEpousesEntreDates(int hommeId, Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Femme> query = session.createQuery(
                "SELECT m.femme FROM Mariage m WHERE m.homme.id = :hommeId " +
                "AND m.dateDebut BETWEEN :dateDebut AND :dateFin", Femme.class);
            query.setParameter("hommeId", hommeId);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher le nombre d'hommes mariés à quatre femmes entre deux dates (Criteria API)
     */
    public long countHommesMarieQuatreFemmes(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Homme> homme = cq.from(Homme.class);
            Join<Homme, Mariage> mariage = homme.join("mariages");
            
            cq.select(cb.count(homme));
            cq.where(
                cb.between(mariage.get("dateDebut"), dateDebut, dateFin)
            );
            cq.groupBy(homme.get("id"));
            cq.having(cb.equal(cb.count(mariage), 4));
            
            Query<Long> query = session.createQuery(cq);
            List<Long> results = query.getResultList();
            return results.size();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    /**
     * Afficher les mariages d'un homme avec tous les détails
     */
    public void afficherMariagesHomme(int hommeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Homme homme = session.get(Homme.class, hommeId);
            if (homme != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());
                
                // Mariages en cours
                Query<Mariage> queryEnCours = session.createQuery(
                    "FROM Mariage m WHERE m.homme.id = :hommeId AND m.dateFin IS NULL", 
                    Mariage.class);
                queryEnCours.setParameter("hommeId", hommeId);
                List<Mariage> mariagesEnCours = queryEnCours.list();
                
                if (!mariagesEnCours.isEmpty()) {
                    System.out.println("\nMariages En Cours :");
                    int index = 1;
                    for (Mariage m : mariagesEnCours) {
                        System.out.println(index + ". Femme : " + m.getFemme().getPrenom() + " " + 
                                         m.getFemme().getNom() + "   Date Début : " + 
                                         sdf.format(m.getDateDebut()) + "    Nbr Enfants : " + 
                                         m.getNombreEnfants());
                        index++;
                    }
                }
                
                // Mariages échoués
                Query<Mariage> queryEchoues = session.createQuery(
                    "FROM Mariage m WHERE m.homme.id = :hommeId AND m.dateFin IS NOT NULL", 
                    Mariage.class);
                queryEchoues.setParameter("hommeId", hommeId);
                List<Mariage> mariagesEchoues = queryEchoues.list();
                
                if (!mariagesEchoues.isEmpty()) {
                    System.out.println("\nMariages échoués :");
                    int index = 1;
                    for (Mariage m : mariagesEchoues) {
                        System.out.println(index + ". Femme : " + m.getFemme().getPrenom() + " " + 
                                         m.getFemme().getNom() + "   Date Début : " + 
                                         sdf.format(m.getDateDebut()));
                        System.out.println("   Date Fin : " + sdf.format(m.getDateFin()) + 
                                         "    Nbr Enfants : " + m.getNombreEnfants());
                        index++;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
