package vsu.cs.prinf.zolotareva.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Component
public class DatabaseInitializer {

    private final DataSource dataSource;

    public DatabaseInitializer(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @PostConstruct
    public void initDB() {
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {

            var groupSql = """
                    CREATE TABLE IF NOT EXISTS groups_table (
                        id UUID PRIMARY KEY,
                        course_number INT NOT NULL,
                        group_number INT NOT NULL
                    )
                    """;
            statement.executeUpdate(groupSql);

            var studentSql = """
                    CREATE TABLE IF NOT EXISTS students_table (
                        id UUID PRIMARY KEY,
                        group_id UUID NOT NULL,
                        last_name TEXT NOT NULL,
                        first_name TEXT NOT NULL,
                        task1_done BOOLEAN NOT NULL,
                        task2_done BOOLEAN NOT NULL,
                        task3_done BOOLEAN NOT NULL,
                        FOREIGN KEY (group_id) REFERENCES groups_table(id) ON DELETE CASCADE
                    )
                    """;
            statement.executeUpdate(studentSql);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}