package com.wayuusoft.facturacion;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "apiDianEntityManagerFactory", transactionManagerRef = "apiDianTransactionManager",
        basePackages = { "com.wayuusoft.facturacion.apiDian.repositoryApiDian"})
public class ApiDianConfig {

    @Autowired
    private Environment env;

    @Bean(name = "apiDianDataSource")
    public DataSource apiDianDatasource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl(env.getProperty("apidian.datasource.url"));
        dataSource.setUsername(env.getProperty("apidian.datasource.username"));
        dataSource.setPassword(env.getProperty("apidian.datasource.password"));
        dataSource.setDriverClassName(env.getProperty("apidian.datasource.driver-class-name"));

        return dataSource;
    }

    @Bean(name = "apiDianEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(apiDianDatasource());
        em.setPackagesToScan("com.wayuusoft.facturacion.apiDian.entitiesApiDian");

        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);

        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", env.getProperty("apidian.jpa.hibernate.ddl-auto"));
        properties.put("hibernate.show-sql", env.getProperty("apidian.jpa.show-sql"));
        properties.put("hibernate.dialect", env.getProperty("apidian.jpa.database-platform"));

        em.setJpaPropertyMap(properties);

        return em;

    }

    @Bean(name = "apiDianTransactionManager")
    public PlatformTransactionManager transactionManager() {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactory().getObject());

        return transactionManager;
    }



}
