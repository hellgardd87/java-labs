package com.danil.labs.config;

import org.flywaydb.core.Flyway;
import javax.sql.DataSource;

public class DatabaseMigration {
    public static void migrate(DataSource dataSource) {
            Flyway flyway = Flyway.configure()
                    .dataSource(dataSource)
                    .defaultSchema(System.getenv("DATABASE_SCHEMA"))
                    .locations("classpath:db/migration")
                    .load();
            flyway.migrate();
    }
}

