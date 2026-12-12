package vsu.cs.prinf.zolotareva.repository;

import vsu.cs.prinf.zolotareva.model.Student;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class StudentDatabaseRepository implements StudentRepository {

    private final DataSource dataSource;

    public StudentDatabaseRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Student create(Student student) {
        var sql = """
                INSERT INTO students_table(id, group_id, last_name, first_name, task1_done, task2_done, task3_done)
                VALUES (?::UUID, ?::UUID, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.id().toString());
            statement.setString(2, student.groupId().toString());
            statement.setString(3, student.lastName());
            statement.setString(4, student.firstName());
            statement.setBoolean(5, student.task1Done());
            statement.setBoolean(6, student.task2Done());
            statement.setBoolean(7, student.task3Done());
            statement.executeUpdate();
            return student;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(UUID id) {
        var sql = """
                DELETE FROM students_table
                WHERE id = ?::UUID
                """;
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, id.toString());
            int deletedRows = statement.executeUpdate();
            return deletedRows > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public Optional<Student> getById(UUID id) {
        var sql = """
                SELECT *
                FROM students_table
                WHERE id = ?::UUID
                """;
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, id.toString());
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return Optional.of(mapRowToStudent(rs));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Student> list() {
        var sql = """
                SELECT *
                FROM students_table
                """;
        try (Connection connection = dataSource.getConnection(); Statement statement = connection.createStatement()) {
            ResultSet rs = statement.executeQuery(sql);
            List<Student> students = new ArrayList<>();
            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }
            return students;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Student> findByGroupId(UUID groupId) {
        var sql = """
                SELECT *
                FROM students_table
                WHERE group_id = ?::UUID
                """;
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, groupId.toString());
            ResultSet rs = statement.executeQuery();
            List<Student> students = new ArrayList<>();
            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }
            return students;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteByGroupId(UUID groupId) {
        var sql = """
                DELETE FROM students_table
                WHERE group_id = ?::UUID
                """;
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, groupId.toString());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getObject("id", UUID.class),
                rs.getObject("group_id", UUID.class),
                rs.getString("last_name"),
                rs.getString("first_name"),
                rs.getBoolean("task1_done"),
                rs.getBoolean("task2_done"),
                rs.getBoolean("task3_done")
        );
    }
}