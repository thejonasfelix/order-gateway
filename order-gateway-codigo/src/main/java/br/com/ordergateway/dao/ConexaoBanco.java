package br.com.ordergateway.dao;

import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.jdbc.core.JdbcTemplate;

public class ConexaoBanco {

    private final JdbcTemplate jdbcTemplate;
    private final BasicDataSource basicDataSource;

    public ConexaoBanco() {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/bd_order_gateway?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");

        dataSource.setUsername("root");
        dataSource.setPassword("Felix2006!");

        this.basicDataSource = dataSource;
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public BasicDataSource getBasicDataSource() {
        return basicDataSource;
    }

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
}