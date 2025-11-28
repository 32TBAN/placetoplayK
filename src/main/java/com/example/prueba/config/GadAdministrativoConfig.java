package com.example.prueba.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import com.zaxxer.hikari.HikariDataSource;

import jakarta.persistence.EntityManagerFactory;

@Configuration(proxyBeanMethods = false)
@EnableJpaRepositories(entityManagerFactoryRef = "gadadministrativoEntityManagerFactory", transactionManagerRef = "gadadministrativoTransactionManager", basePackages = {
    "com.gad.salcedo.administrativo.repository.GadAdministrativo"
})
public class GadAdministrativoConfig {

  
  @Bean(name = "gadadministrativo")
  @Primary
  @ConfigurationProperties("administrativo.datasource.gadadministrativo")
  public DataSourceProperties dataSourceProperties() {
    return new DataSourceProperties();
  }

  @Bean(name = "gadadministrativoDatasource")
  @Primary
  @ConfigurationProperties("administrativo.datasource.gadadministrativo.configuration")
  public HikariDataSource gadadministrativoDataSource(
      @Qualifier("gadadministrativo") DataSourceProperties gadadministrativoDataSourceProperties) {
    return gadadministrativoDataSourceProperties.initializeDataSourceBuilder().type(HikariDataSource.class).build();
  }

  @Bean(name = "gadadministrativoEntityManagerFactory")
  public LocalContainerEntityManagerFactoryBean entityManagerFactoryBean(
      @Qualifier("gadadministrativoDatasource") DataSource dataSource) {
    LocalContainerEntityManagerFactoryBean factoryBean = new LocalContainerEntityManagerFactoryBean();
    factoryBean.setDataSource(dataSource);
    factoryBean.setPackagesToScan("com.gad.salcedo.administrativo.entity.GadAdministrativo");
    HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
    factoryBean.setJpaVendorAdapter(vendorAdapter);
    return factoryBean;
  }

  @Bean("gadadministrativoTransactionManager")
  public PlatformTransactionManager platformTransactionManager(
      @Qualifier("gadadministrativoEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
    return new JpaTransactionManager(entityManagerFactory);
  }
}
