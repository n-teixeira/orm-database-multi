package com.condominio.orm.jdbc.config;

import org.h2.jdbcx.JdbcDataSource;
import com.mysql.cj.jdbc.MysqlDataSource;
import org.postgresql.ds.PGSimpleDataSource;

import javax.sql.DataSource;

public class DataSourceFactory {
    
    public static DataSource createH2DataSource() {
        JdbcDataSource ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:condominio;DB_CLOSE_DELAY=-1;INIT=RUNSCRIPT FROM 'classpath:schema.sql'");
        ds.setUser("sa");
        ds.setPassword("");
        return ds;
    }
    
    public static DataSource createPostgreSQLDataSource() {
        PGSimpleDataSource ds = new PGSimpleDataSource();
        ds.setServerNames(new String[]{"localhost"});
        ds.setPortNumbers(new int[]{5432});
        ds.setDatabaseName("condominio");
        ds.setUser("postgres");
        ds.setPassword("postgres");
        return ds;
    }
    
    public static DataSource createMySQLDataSource() {
        MysqlDataSource ds = new MysqlDataSource();
        ds.setURL("jdbc:mysql://localhost:3306/condominio");
        ds.setUser("root");
        ds.setPassword("root");
        return ds;
    }
}

