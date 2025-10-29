# Évaluations - Applications Hibernate/JPA

Ce dépôt contient les solutions pour les trois exercices d'évaluation sur Hibernate et JPA.

## Structure du Projet

```
Evaluation/
├── Exercice1/          # Application de gestion de stock
├── Exercice2/          # Application de gestion de projets
└── Exercice3/          # Application de gestion de l'état civil
```

## Prérequis

- Java JDK 8 ou supérieur
- MySQL Server 5.7 ou supérieur
- Maven 3.6 ou supérieur

## Configuration de la Base de Données

1. Installez et démarrez MySQL Server
2. Créez un utilisateur MySQL (ou utilisez root)
3. Les bases de données seront créées automatiquement grâce à `createDatabaseIfNotExist=true`

### Bases de données créées :
- `gestion_stock` (Exercice 1)
- `gestion_projets` (Exercice 2)
- `etat_civil` (Exercice 3)

## Configuration

Modifiez le fichier `application.properties` dans chaque exercice si nécessaire :

```properties
hibernate.connection.username=root
hibernate.connection.password=votre_mot_de_passe
```

## Exercice 1 - Application de Gestion de Stock

### Description
Gestion du stock d'un magasin de produits informatiques avec catégories, produits, commandes et lignes de commande.

### Fonctionnalités
- CRUD complet pour toutes les entités
- Afficher les produits par catégorie
- Afficher les produits commandés entre deux dates
- Afficher les détails d'une commande
- Recherche de produits par prix (requête nommée)

### Exécution
```bash
cd Exercice1
mvn clean compile
mvn exec:java -Dexec.mainClass="ma.projet.test.TestExercice1"
```

## Exercice 2 - Application de Gestion de Projets

### Description
Suivi du temps passé sur les projets et calcul des coûts globaux pour un bureau d'études.

### Fonctionnalités
- CRUD complet pour toutes les entités
- Afficher les tâches réalisées par un employé
- Afficher les projets gérés par un employé
- Afficher les tâches planifiées et réalisées pour un projet
- Recherche de tâches par prix (requête nommée)
- Tâches réalisées entre deux dates

### Exécution
```bash
cd Exercice2
mvn clean compile
mvn exec:java -Dexec.mainClass="ma.projet.test.TestExercice2"
```

## Exercice 3 - Application de Gestion de l'État Civil

### Description
Gestion des citoyens et de leurs relations matrimoniales dans une province.

### Fonctionnalités
- CRUD complet pour toutes les entités
- Afficher les épouses d'un homme entre deux dates
- Nombre d'enfants d'une femme entre deux dates (requête native nommée)
- Femmes mariées au moins deux fois (requête nommée)
- Hommes mariés à quatre femmes entre deux dates (Criteria API)
- Affichage détaillé des mariages d'un homme

### Programme de Test
Le programme de test réalise les 8 points demandés :
1. Créer 10 femmes et 5 hommes
2. Afficher la liste des femmes
3. Afficher la femme la plus âgée
4. Afficher les épouses d'un homme donné
5. Afficher le nombre d'enfants d'une femme entre deux dates
6. Afficher les femmes mariées deux fois ou plus
7. Afficher les hommes mariés à quatre femmes entre deux dates
8. Afficher les mariages d'un homme avec tous les détails

### Exécution
```bash
cd Exercice3
mvn clean compile
mvn exec:java -Dexec.mainClass="ma.projet.test.TestExercice3"
```

## Architecture

Chaque exercice suit une architecture en couches :

### Couche Persistance
- **Entités** : Classes JPA annotées avec `@Entity`
- **HibernateUtil** : Configuration et gestion de la SessionFactory
- **application.properties** : Configuration de la connexion MySQL

### Couche Service
- **IDao** : Interface générique pour les opérations CRUD
- **Services** : Implémentations spécifiques avec méthodes métier

### Couche Test
- **Classes de test** : Programmes pour valider toutes les fonctionnalités

## Technologies Utilisées

- **JPA 2.2** : Spécification pour la persistance
- **Hibernate 5.6.15** : Implémentation JPA
- **MySQL 8.0** : Base de données relationnelle
- **Maven** : Gestion des dépendances et build

## Notes Importantes

1. **Requêtes Nommées** : Utilisées dans plusieurs endroits pour améliorer la lisibilité
2. **Requêtes Natives** : Utilisées dans l'exercice 3 pour des requêtes SQL complexes
3. **Criteria API** : Utilisée dans l'exercice 3 pour des recherches dynamiques
4. **Clés Composites** : Utilisées pour les tables de liaison (EmployeTache, Mariage)

## Dépannage

### Erreur de connexion MySQL
Vérifiez :
- MySQL est bien démarré
- Le nom d'utilisateur et mot de passe dans `application.properties`
- Le port MySQL (par défaut 3306)

### Erreur de compilation
```bash
mvn clean install
```

### Erreur Hibernate
Vérifiez les logs SQL avec `hibernate.show_sql=true`

## Auteur

Projet d'évaluation - Hibernate & JPA
