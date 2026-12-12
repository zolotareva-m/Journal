package vsu.cs.prinf.zolotareva.repository;

import vsu.cs.prinf.zolotareva.model.Group;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class GroupDatabaseRepository implements GroupRepository {

    private final DataSource dataSource;

    public GroupDatabaseRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Group create(Group group) {
        var sql = """
                INSERT INTO groups_table(id, course_number, group_number)
                VALUES (?::UUID, ?, ?)
                """;
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, group.id().toString());
            statement.setInt(2, group.courseNumber());
            statement.setInt(3, group.groupNumber());
            statement.executeUpdate();
            return group;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(UUID id) {
        var sql = "DELETE FROM groups_table WHERE id = ?::UUID";
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, id.toString());
            int deletedRows = statement.executeUpdate();
            return deletedRows > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public Optional<Group> getById(UUID id) {
        var sql = "SELECT id, course_number, group_number FROM groups_table WHERE id = ?::UUID";
        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, id.toString());
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return Optional.of(mapRowToGroup(rs));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Group> list() {
        var sql = "SELECT id, course_number, group_number FROM groups_table";
        try (Connection connection = dataSource.getConnection(); Statement statement = connection.createStatement()) {
            ResultSet rs = statement.executeQuery(sql);
            List<Group> groups = new ArrayList<>();
            while (rs.next()) {
                groups.add(mapRowToGroup(rs));
            }
            return groups;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Group mapRowToGroup(ResultSet rs) throws SQLException {
        return new Group(
                rs.getObject("id", UUID.class),
                rs.getInt("course_number"),
                rs.getInt("group_number")
        );
    }
}