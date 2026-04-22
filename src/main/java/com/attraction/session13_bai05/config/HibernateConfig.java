package com.attraction.session13_bai05.config;

import com.attraction.session13_bai05.entity.BenhNhan;
import com.attraction.session13_bai05.entity.DonThuoc;
import com.attraction.session13_bai05.entity.Thuoc;
import jakarta.annotation.PreDestroy;
import java.util.HashMap;
import java.util.Map;
import javax.sql.DataSource;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HibernateConfig {

    private StandardServiceRegistry serviceRegistry;

    @Bean
    public SessionFactory sessionFactory(DataSource dataSource) {
        Map<String, Object> settings = new HashMap<>();
        settings.put("hibernate.connection.datasource", dataSource);
        settings.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        settings.put("hibernate.hbm2ddl.auto", "update");
        settings.put("hibernate.show_sql", "true");
        settings.put("hibernate.format_sql", "true");

        serviceRegistry = new StandardServiceRegistryBuilder()
            .applySettings(settings)
            .build();

        return new MetadataSources(serviceRegistry)
            .addAnnotatedClass(BenhNhan.class)
            .addAnnotatedClass(Thuoc.class)
            .addAnnotatedClass(DonThuoc.class)
            .buildMetadata()
            .buildSessionFactory();
    }

    @PreDestroy
    public void destroy() {
        if (serviceRegistry != null) {
            StandardServiceRegistryBuilder.destroy(serviceRegistry);
        }
    }
}

