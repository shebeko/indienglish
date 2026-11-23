package io.github.shebeko.quiz.migration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@Profile("migration")
public class MysqlMigrationConfig {

    @Bean
    JdbcTemplate mysqlMigrationJdbcTemplate(
            @Value("${migration.mysql.url}") String url,
            @Value("${migration.mysql.username}") String username,
            @Value("${migration.mysql.password}") String password,
            @Value("${migration.mysql.driver-class-name}") String driverClassName) {
        var dataSource = new DriverManagerDataSource();
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        dataSource.setDriverClassName(driverClassName);
        return new JdbcTemplate(dataSource);
    }
}