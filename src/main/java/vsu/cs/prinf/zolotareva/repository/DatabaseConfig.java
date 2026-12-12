package vsu.cs.prinf.zolotareva.repository;

import org.postgresql.ds.PGSimpleDataSource;

import javax.sql.DataSource;

public class DatabaseConfig {
    public static DataSource connectDB() {
        var datasource = new PGSimpleDataSource();
        datasource.setServerNames(new String[]{"localhost"});
        datasource.setPortNumbers(new int[]{5432});
        datasource.setDatabaseName("journal");
        datasource.setUser("journal");
        datasource.setPassword("journal");
        return datasource;
    }
}