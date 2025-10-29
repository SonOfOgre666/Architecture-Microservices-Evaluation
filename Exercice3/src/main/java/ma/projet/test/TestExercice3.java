package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Programme de test pour l'Exercice 3
 * Points testés :
 * 1. Créer 10 femmes et 5 hommes
 * 2. Afficher la liste des femmes
 * 3. Afficher la femme la plus âgée
 * 4. Afficher les épouses d'un homme donné
 * 5. Afficher le nombre d'enfants d'une femme entre deux dates
 * 6. Afficher les femmes mariées deux fois ou plus
 * 7. Afficher les hommes mariés à quatre femmes entre deux dates
 * 8. Afficher les mariages d'un homme avec tous les détails
 */
public class TestExercice3 {
    
    public static void main(String[] args) {
        // Initialiser les services
        HommeService hommeService = new HommeService();
        FemmeService femmeService = new FemmeService();
        MariageService mariageService = new MariageService();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        try {
            // ============================================================
            // POINT 1 : Créer 10 femmes et 5 hommes
            // ============================================================
            System.out.println("=== POINT 1 : Création de 10 femmes et 5 hommes ===\n");
            
            // Créer 10 femmes
            Femme f1 = new Femme("RAMI", "SALIMA", "0611111111", "Casablanca", sdf.parse("15/03/1970"));
            Femme f2 = new Femme("ALI", "AMAL", "0622222222", "Rabat", sdf.parse("20/05/1975"));
            Femme f3 = new Femme("ALAOUI", "WAFA", "0633333333", "Fès", sdf.parse("10/07/1980"));
            Femme f4 = new Femme("ALAMI", "KARIMA", "0644444444", "Marrakech", sdf.parse("25/09/1968"));
            Femme f5 = new Femme("BENNANI", "NADIA", "0655555555", "Tanger", sdf.parse("05/11/1985"));
            Femme f6 = new Femme("IDRISSI", "LATIFA", "0666666666", "Meknès", sdf.parse("12/01/1978"));
            Femme f7 = new Femme("MANSOURI", "AMINA", "0677777777", "Agadir", sdf.parse("18/04/1982"));
            Femme f8 = new Femme("BENNANI", "FATIMA", "0688888888", "Oujda", sdf.parse("22/06/1965"));
            Femme f9 = new Femme("ZAHRAOUI", "KHADIJA", "0699999999", "Tétouan", sdf.parse("30/08/1990"));
            Femme f10 = new Femme("FILALI", "SAMIRA", "0600000000", "Kénitra", sdf.parse("14/12/1988"));
            
            femmeService.create(f1);
            femmeService.create(f2);
            femmeService.create(f3);
            femmeService.create(f4);
            femmeService.create(f5);
            femmeService.create(f6);
            femmeService.create(f7);
            femmeService.create(f8);
            femmeService.create(f9);
            femmeService.create(f10);
            System.out.println("10 femmes créées avec succès");
            
            // Créer 5 hommes
            Homme h1 = new Homme("SAFI", "SAID", "0711111111", "Casablanca", sdf.parse("10/01/1965"));
            Homme h2 = new Homme("TAZI", "YOUSSEF", "0722222222", "Rabat", sdf.parse("20/02/1970"));
            Homme h3 = new Homme("BERRADA", "OMAR", "0733333333", "Fès", sdf.parse("15/03/1975"));
            Homme h4 = new Homme("KETTANI", "KARIM", "0744444444", "Marrakech", sdf.parse("25/04/1968"));
            Homme h5 = new Homme("NACIRI", "AMINE", "0755555555", "Tanger", sdf.parse("30/05/1980"));
            
            hommeService.create(h1);
            hommeService.create(h2);
            hommeService.create(h3);
            hommeService.create(h4);
            hommeService.create(h5);
            System.out.println("5 hommes créés avec succès\n");
            
            // Créer des mariages pour les tests
            System.out.println("=== Création des mariages de test ===");
            
            // Mariages pour h1 (SAFI SAID) - 4 mariages dont 3 en cours et 1 échoué
            Mariage m1 = new Mariage(h1, f1, sdf.parse("03/09/1990"), null, 4);
            Mariage m2 = new Mariage(h1, f2, sdf.parse("03/09/1995"), null, 2);
            Mariage m3 = new Mariage(h1, f3, sdf.parse("04/11/2000"), null, 3);
            Mariage m4 = new Mariage(h1, f4, sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0);
            
            // Mariages pour h2 - 2 mariages
            Mariage m5 = new Mariage(h2, f5, sdf.parse("10/06/1995"), null, 3);
            Mariage m6 = new Mariage(h2, f6, sdf.parse("15/08/2000"), null, 2);
            
            // Mariages pour h3 - 1 mariage
            Mariage m7 = new Mariage(h3, f7, sdf.parse("20/05/1998"), null, 4);
            
            // Mariages multiples pour f8 (pour test femme mariée 2 fois ou plus)
            Mariage m8 = new Mariage(h4, f8, sdf.parse("01/01/1990"), sdf.parse("01/01/1995"), 2);
            Mariage m9 = new Mariage(h5, f8, sdf.parse("01/06/1996"), null, 3);
            
            // Mariages multiples pour f1 (pour test femme mariée 2 fois ou plus)
            // f1 est déjà mariée avec h1, ajoutons un ancien mariage
            Mariage m10 = new Mariage(h3, f1, sdf.parse("01/01/1988"), sdf.parse("01/01/1989"), 1);
            
            mariageService.create(m1);
            mariageService.create(m2);
            mariageService.create(m3);
            mariageService.create(m4);
            mariageService.create(m5);
            mariageService.create(m6);
            mariageService.create(m7);
            mariageService.create(m8);
            mariageService.create(m9);
            mariageService.create(m10);
            System.out.println("Mariages créés avec succès\n");
            
            // ============================================================
            // POINT 2 : Afficher la liste des femmes
            // ============================================================
            System.out.println("=== POINT 2 : Liste des femmes ===");
            List<Femme> toutesFemmes = femmeService.findAll();
            for (Femme f : toutesFemmes) {
                System.out.println("- " + f.getPrenom() + " " + f.getNom() + 
                                   ", née le " + sdf.format(f.getDateNaissance()) +
                                   ", Tél: " + f.getTelephone());
            }
            System.out.println();
            
            // ============================================================
            // POINT 3 : Afficher la femme la plus âgée
            // ============================================================
            System.out.println("=== POINT 3 : La femme la plus âgée ===");
            Femme femmePlusAgee = femmeService.findFemmePlusAgee();
            if (femmePlusAgee != null) {
                System.out.println("Femme la plus âgée : " + femmePlusAgee.getPrenom() + " " + 
                                   femmePlusAgee.getNom() + ", née le " + 
                                   sdf.format(femmePlusAgee.getDateNaissance()));
                
                // Calculer l'âge
                long ageEnMillis = new Date().getTime() - femmePlusAgee.getDateNaissance().getTime();
                long ageEnAnnees = ageEnMillis / (1000L * 60 * 60 * 24 * 365);
                System.out.println("Âge : " + ageEnAnnees + " ans");
            }
            System.out.println();
            
            // ============================================================
            // POINT 4 : Afficher les épouses d'un homme donné
            // ============================================================
            System.out.println("=== POINT 4 : Les épouses de " + h1.getNom() + " " + h1.getPrenom() + " ===");
            List<Mariage> mariagesH1 = h1.getMariages();
            // Recharger depuis la base
            List<Femme> epousesH1 = hommeService.findEpousesEntreDates(h1.getId(), 
                                                                        sdf.parse("01/01/1985"), 
                                                                        sdf.parse("31/12/2025"));
            for (Femme epouse : epousesH1) {
                System.out.println("- " + epouse.getPrenom() + " " + epouse.getNom());
            }
            System.out.println();
            
            // ============================================================
            // POINT 5 : Nombre d'enfants d'une femme entre deux dates
            // ============================================================
            System.out.println("=== POINT 5 : Nombre d'enfants de " + f1.getPrenom() + " " + 
                             f1.getNom() + " entre 1988 et 1995 ===");
            int nombreEnfants = femmeService.getNombreEnfantsEntreDates(f1.getId(), 
                                                                         sdf.parse("01/01/1988"), 
                                                                         sdf.parse("31/12/1995"));
            System.out.println("Nombre d'enfants : " + nombreEnfants);
            System.out.println();
            
            // ============================================================
            // POINT 6 : Femmes mariées deux fois ou plus
            // ============================================================
            System.out.println("=== POINT 6 : Femmes mariées deux fois ou plus ===");
            List<Femme> femmesMarieesDeuxFois = femmeService.findFemmesMarieesDeuxFoisOuPlus();
            if (femmesMarieesDeuxFois != null && !femmesMarieesDeuxFois.isEmpty()) {
                for (Femme f : femmesMarieesDeuxFois) {
                    System.out.println("- " + f.getPrenom() + " " + f.getNom());
                }
            } else {
                System.out.println("Aucune femme mariée deux fois ou plus trouvée.");
            }
            System.out.println();
            
            // ============================================================
            // POINT 7 : Hommes mariés à quatre femmes entre deux dates
            // ============================================================
            System.out.println("=== POINT 7 : Nombre d'hommes mariés à 4 femmes entre 1989 et 2001 ===");
            long nbHommesQuatreFemmes = hommeService.countHommesMarieQuatreFemmes(
                                                                sdf.parse("01/01/1989"), 
                                                                sdf.parse("31/12/2001"));
            System.out.println("Nombre d'hommes mariés à 4 femmes : " + nbHommesQuatreFemmes);
            System.out.println();
            
            // ============================================================
            // POINT 8 : Mariages d'un homme avec tous les détails
            // ============================================================
            System.out.println("=== POINT 8 : Détails des mariages de " + h1.getNom() + " " + 
                             h1.getPrenom() + " ===");
            hommeService.afficherMariagesHomme(h1.getId());
            System.out.println();
            
            System.out.println("\n========================================");
            System.out.println("Tous les tests ont été exécutés avec succès !");
            System.out.println("========================================");
            
        } catch (ParseException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
