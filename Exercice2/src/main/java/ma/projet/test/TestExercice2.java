package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestExercice2 {
    
    public static void main(String[] args) {
        // Initialiser les services
        EmployeService employeService = new EmployeService();
        ProjetService projetService = new ProjetService();
        TacheService tacheService = new TacheService();
        EmployeTacheService employeTacheService = new EmployeTacheService();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        try {
            // 1. Créer des employés
            System.out.println("=== Création des employés ===");
            Employe emp1 = new Employe("ALAMI", "Ahmed", "0612345678");
            Employe emp2 = new Employe("BENNANI", "Fatima", "0623456789");
            Employe emp3 = new Employe("IDRISSI", "Mohammed", "0634567890");
            
            employeService.create(emp1);
            employeService.create(emp2);
            employeService.create(emp3);
            System.out.println("Employés créés avec succès\n");
            
            // 2. Créer des projets
            System.out.println("=== Création des projets ===");
            Date dateDebut1 = sdf.parse("14/01/2013");
            Date dateDebut2 = sdf.parse("01/03/2013");
            
            Projet projet1 = new Projet("Gestion de stock", dateDebut1, emp1);
            Projet projet2 = new Projet("Système de facturation", dateDebut2, emp2);
            
            projetService.create(projet1);
            projetService.create(projet2);
            System.out.println("Projets créés avec succès\n");
            
            // 3. Créer des tâches
            System.out.println("=== Création des tâches ===");
            Tache tache1 = new Tache("Analyse", sdf.parse("05/02/2013"), 
                                     sdf.parse("25/02/2013"), 1200, projet1);
            Tache tache2 = new Tache("Conception", sdf.parse("05/03/2013"), 
                                     sdf.parse("20/03/2013"), 1500, projet1);
            Tache tache3 = new Tache("Développement", sdf.parse("05/04/2013"), 
                                     sdf.parse("30/04/2013"), 2000, projet1);
            Tache tache4 = new Tache("Test", sdf.parse("01/05/2013"), 
                                     sdf.parse("15/05/2013"), 800, projet1);
            Tache tache5 = new Tache("Analyse", sdf.parse("10/03/2013"), 
                                     sdf.parse("25/03/2013"), 1100, projet2);
            
            tacheService.create(tache1);
            tacheService.create(tache2);
            tacheService.create(tache3);
            tacheService.create(tache4);
            tacheService.create(tache5);
            System.out.println("Tâches créées avec succès\n");
            
            // 4. Créer des affectations employé-tâche
            System.out.println("=== Création des affectations ===");
            EmployeTache et1 = new EmployeTache(emp1, tache1, 
                                                sdf.parse("10/02/2013"), sdf.parse("20/02/2013"));
            EmployeTache et2 = new EmployeTache(emp2, tache2, 
                                                sdf.parse("10/03/2013"), sdf.parse("15/03/2013"));
            EmployeTache et3 = new EmployeTache(emp3, tache3, 
                                                sdf.parse("10/04/2013"), sdf.parse("25/04/2013"));
            
            employeTacheService.create(et1);
            employeTacheService.create(et2);
            employeTacheService.create(et3);
            System.out.println("Affectations créées avec succès\n");
            
            // 5. Test : Liste des tâches réalisées par un employé
            System.out.println("=== Tâches réalisées par " + emp1.getNom() + " ===");
            List<Tache> tachesEmp1 = employeService.findTachesRealiseesParEmploye(emp1.getId());
            for (Tache t : tachesEmp1) {
                System.out.println("Tâche: " + t.getNom() + ", Projet: " + t.getProjet().getNom());
            }
            System.out.println();
            
            // 6. Test : Liste des projets gérés par un employé
            System.out.println("=== Projets gérés par " + emp1.getNom() + " ===");
            List<Projet> projetsEmp1 = employeService.findProjetsGeresParEmploye(emp1.getId());
            for (Projet p : projetsEmp1) {
                System.out.println("Projet: " + p.getNom() + ", Date début: " + sdf.format(p.getDateDebut()));
            }
            System.out.println();
            
            // 7. Test : Liste des tâches planifiées pour un projet
            System.out.println("=== Tâches planifiées pour le projet " + projet1.getNom() + " ===");
            List<Tache> tachesProjet1 = projetService.findTachesPlanifieesParProjet(projet1.getId());
            for (Tache t : tachesProjet1) {
                System.out.println("Tâche: " + t.getNom() + ", Prix: " + t.getPrix() + " DH");
            }
            System.out.println();
            
            // 8. Test : Tâches réalisées avec dates réelles
            System.out.println("=== Tâches réalisées avec dates réelles ===");
            projetService.afficherTachesReellesParProjet(projet1.getId());
            System.out.println();
            
            // 9. Test : Tâches dont le prix est supérieur à 1000 DH
            System.out.println("=== Tâches dont le prix est supérieur à 1000 DH ===");
            List<Tache> tachesCheres = tacheService.findByPrixSuperieur(1000.0);
            for (Tache t : tachesCheres) {
                System.out.println("Tâche: " + t.getNom() + ", Prix: " + t.getPrix() + 
                                   " DH, Projet: " + t.getProjet().getNom());
            }
            System.out.println();
            
            // 10. Test : Tâches réalisées entre deux dates
            System.out.println("=== Tâches réalisées entre le 01/02/2013 et 31/03/2013 ===");
            Date debut = sdf.parse("01/02/2013");
            Date fin = sdf.parse("31/03/2013");
            List<Tache> tachesEntreDates = tacheService.findTachesReellesEntreDates(debut, fin);
            for (Tache t : tachesEntreDates) {
                System.out.println("Tâche: " + t.getNom() + ", Projet: " + t.getProjet().getNom());
            }
            
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
