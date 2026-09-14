package com.example.stockcontrol;

import java.sql.Connection;
import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class databasetest implements CommandLineRunner {

    private final DataSource dataSource;

    public databasetest(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) {

        try (Connection conn = dataSource.getConnection()) {

            System.out.println("MYSQL CONNECTION SUCCESS");
            System.out.println("Database: " + conn.getCatalog());
            System.out.println("URL: " + conn.getMetaData().getURL());
            System.out.println("User: " + conn.getMetaData().getUserName());

        } catch (Exception e) {

            System.out.println("MYSQL CONNECTION FAILED");
            e.printStackTrace();
        }
    }
}