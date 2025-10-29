package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommande;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestExercice1 {
    
    public static void main(String[] args) {
        // Initialiser les services
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();
        LigneCommandeService ligneCommandeService = new LigneCommandeService();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        try {
            // 1. Créer des catégories
            System.out.println("=== Création des catégories ===");
            Categorie cat1 = new Categorie("INFO", "Informatique");
            Categorie cat2 = new Categorie("ELEC", "Électronique");
            Categorie cat3 = new Categorie("BUREAU", "Bureautique");
            
            categorieService.create(cat1);
            categorieService.create(cat2);
            categorieService.create(cat3);
            System.out.println("Catégories créées avec succès\n");
            
            // 2. Créer des produits
            System.out.println("=== Création des produits ===");
            Produit p1 = new Produit("ES12", 120, cat1);
            Produit p2 = new Produit("ZR85", 100, cat1);
            Produit p3 = new Produit("EE85", 200, cat2);
            Produit p4 = new Produit("RE72", 80, cat3);
            Produit p5 = new Produit("TB53", 150, cat2);
            
            produitService.create(p1);
            produitService.create(p2);
            produitService.create(p3);
            produitService.create(p4);
            produitService.create(p5);
            System.out.println("Produits créés avec succès\n");
            
            // 3. Créer des commandes
            System.out.println("=== Création des commandes ===");
            Date date1 = sdf.parse("14/03/2013");
            Date date2 = sdf.parse("20/03/2013");
            Date date3 = sdf.parse("15/01/2013");
            
            Commande cmd1 = new Commande(date1);
            Commande cmd2 = new Commande(date2);
            Commande cmd3 = new Commande(date3);
            
            commandeService.create(cmd1);
            commandeService.create(cmd2);
            commandeService.create(cmd3);
            System.out.println("Commandes créées avec succès\n");
            
            // 4. Créer des lignes de commande
            System.out.println("=== Création des lignes de commande ===");
            LigneCommande lc1 = new LigneCommande(p1, cmd1, 7);
            LigneCommande lc2 = new LigneCommande(p2, cmd1, 14);
            LigneCommande lc3 = new LigneCommande(p3, cmd1, 5);
            LigneCommande lc4 = new LigneCommande(p4, cmd2, 10);
            LigneCommande lc5 = new LigneCommande(p5, cmd3, 8);
            
            ligneCommandeService.create(lc1);
            ligneCommandeService.create(lc2);
            ligneCommandeService.create(lc3);
            ligneCommandeService.create(lc4);
            ligneCommandeService.create(lc5);
            System.out.println("Lignes de commande créées avec succès\n");
            
            // 5. Test : Afficher la liste des produits par catégorie
            System.out.println("=== Produits de la catégorie Informatique ===");
            List<Produit> produitsInfo = produitService.findByCategorie(cat1);
            for (Produit p : produitsInfo) {
                System.out.println("Référence: " + p.getReference() + 
                                   ", Prix: " + p.getPrix() + " DH");
            }
            System.out.println();
            
            // 6. Test : Afficher les produits commandés entre deux dates
            System.out.println("=== Produits commandés entre le 10/03/2013 et 25/03/2013 ===");
            Date dateDebut = sdf.parse("10/03/2013");
            Date dateFin = sdf.parse("25/03/2013");
            List<Produit> produitsCommandes = commandeService.findProduitsCommandesEntreDates(dateDebut, dateFin);
            for (Produit p : produitsCommandes) {
                System.out.println("Référence: " + p.getReference() + 
                                   ", Prix: " + p.getPrix() + " DH, Catégorie: " + 
                                   p.getCategorie().getLibelle());
            }
            System.out.println();
            
            // 7. Test : Afficher les produits d'une commande donnée
            System.out.println("=== Détails de la commande ===");
            commandeService.afficherProduitsCommande(cmd1.getId());
            System.out.println();
            
            // 8. Test : Afficher les produits dont le prix est supérieur à 100 DH
            System.out.println("=== Produits dont le prix est supérieur à 100 DH ===");
            List<Produit> produitsChers = produitService.findByPrixSuperieur(100.0);
            for (Produit p : produitsChers) {
                System.out.println("Référence: " + p.getReference() + 
                                   ", Prix: " + p.getPrix() + " DH, Catégorie: " + 
                                   p.getCategorie().getLibelle());
            }
            System.out.println();
            
            // 9. Test : Afficher tous les produits
            System.out.println("=== Liste complète des produits ===");
            List<Produit> tousProduits = produitService.findAll();
            for (Produit p : tousProduits) {
                System.out.println("Référence: " + p.getReference() + 
                                   ", Prix: " + p.getPrix() + " DH, Catégorie: " + 
                                   p.getCategorie().getLibelle());
            }
            
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
