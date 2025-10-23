package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    // SessionFactory Hibernate unique
    private static SessionFactory sessionFactory;

    static {
        try {
            // Crée la SessionFactory à partir du fichier hibernate.cfg.xml
            Configuration configuration = new Configuration();
            configuration.configure();

            // Créer la SessionFactory
            sessionFactory = configuration.buildSessionFactory();
            System.out.println("✅ SessionFactory Hibernate initialisée !");
        } catch (Throwable ex) {
            System.err.println("❌ Échec de création de la SessionFactory : " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Méthode pour obtenir la SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    // Méthode pour fermer Hibernate proprement
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
