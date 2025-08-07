package jm.task.core.jdbc.util;

import jm.task.core.jdbc.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

public class Util {
    private static final String URL = "jdbc:mysql://localhost:3306/mydbtest";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "1f3p1742A!"; // ← замените на ваш пароль
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();

                // Настройки подключения
                configuration.setProperty(Environment.DRIVER, DRIVER);
                configuration.setProperty(Environment.URL, URL);
                configuration.setProperty(Environment.USER, USERNAME);
                configuration.setProperty(Environment.PASS, PASSWORD);

                // Диалект
                configuration.setProperty(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");

                // Настройки пула соединений (опционально)
                configuration.setProperty(Environment.C3P0_MIN_SIZE, "5");
                configuration.setProperty(Environment.C3P0_MAX_SIZE, "20");
                configuration.setProperty(Environment.C3P0_ACQUIRE_INCREMENT, "1");
                configuration.setProperty(Environment.C3P0_TIMEOUT, "300");
                configuration.setProperty(Environment.C3P0_MAX_STATEMENTS, "50");

                // Добавляем сущность
                configuration.addAnnotatedClass(User.class);

                // Создаём ServiceRegistry
                StandardServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties())
                        .build();

                // Создаём SessionFactory
                sessionFactory = configuration.buildSessionFactory(serviceRegistry);

            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Ошибка при создании SessionFactory", e);
            }
        }
        return sessionFactory;
    }

    // Закрытие SessionFactory
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}

