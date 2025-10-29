package ma.projet.util;

import ma.projet.classes.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.FileInputStream;
import java.util.Properties;

public class HibernateUtil {
    
    private static SessionFactory sessionFactory;
    
    static {
        try {
            // Charger les propriétés depuis application.properties
            Properties properties = new Properties();
            properties.load(HibernateUtil.class.getClassLoader()
                    .getResourceAsStream("application.properties"));
            
            // Configuration Hibernate
            Configuration configuration = new Configuration();
            
            // Ajouter les propriétés
            configuration.setProperty("hibernate.connection.driver_class",
                    properties.getProperty("hibernate.connection.driver_class"));
            configuration.setProperty("hibernate.connection.url",
                    properties.getProperty("hibernate.connection.url"));
            configuration.setProperty("hibernate.connection.username",
                    properties.getProperty("hibernate.connection.username"));
            configuration.setProperty("hibernate.connection.password",
                    properties.getProperty("hibernate.connection.password"));
            configuration.setProperty("hibernate.dialect",
                    properties.getProperty("hibernate.dialect"));
            configuration.setProperty("hibernate.hbm2ddl.auto",
                    properties.getProperty("hibernate.hbm2ddl.auto"));
            configuration.setProperty("hibernate.show_sql",
                    properties.getProperty("hibernate.show_sql"));
            configuration.setProperty("hibernate.format_sql",
                    properties.getProperty("hibernate.format_sql"));
            
            // Ajouter les classes annotées
            configuration.addAnnotatedClass(Categorie.class);
            configuration.addAnnotatedClass(Produit.class);
            configuration.addAnnotatedClass(Commande.class);
            configuration.addAnnotatedClass(LigneCommande.class);
            
            // Créer la SessionFactory
            sessionFactory = configuration.buildSessionFactory();
            
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExceptionInInitializerError("Échec de l'initialisation de SessionFactory");
        }
    }
    
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
