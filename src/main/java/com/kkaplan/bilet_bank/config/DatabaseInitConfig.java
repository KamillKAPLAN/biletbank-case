package com.kkaplan.bilet_bank.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DatabaseInitConfig {
    
	@Value("${spring.datasource.url}")
    private String datasourceUrl;

    @Value("${custom.database.name}")
    private String dbName;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;
    
    @Bean
    public DataSource dataSource() throws SQLException {
        // 1. Önce 'postgres' veritabanına bağlanıp hedef DB'yi oluştur
        try (Connection connection = DriverManager.getConnection(datasourceUrl, username, password);
             Statement statement = connection.createStatement()) {
            
            var resultSet = statement.executeQuery("SELECT 1 FROM pg_database WHERE datname = '" + dbName + "'");
            if (!resultSet.next()) {
                statement.executeUpdate("CREATE DATABASE " + dbName);
                System.out.println("Veritabanı bulunamadı, oluşturuldu: " + dbName);
            } else {
                System.out.println("Veritabanı zaten mevcut: " + dbName);
            }
        } catch (SQLException e) {
            System.err.println("Veritabanı oluşturulamadı. Hata: " + e.getMessage());
        }

        // 2. Şimdi bağlantı havuzunu (Hikari) asıl veritabanına yönlendirip döndür
        HikariConfig config = new HikariConfig();
        // URL'yi dinamik olarak değiştiriyoruz: .../postgres -> .../bilet_bank_db
        String targetUrl = datasourceUrl.substring(0, datasourceUrl.lastIndexOf("/") + 1) + dbName;
        
        config.setJdbcUrl(targetUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName("org.postgresql.Driver");

        return new HikariDataSource(config);
    }
}