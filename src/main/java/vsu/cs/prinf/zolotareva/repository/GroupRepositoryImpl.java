package vsu.cs.prinf.zolotareva.repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import vsu.cs.prinf.zolotareva.model.Group;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class GroupRepositoryImpl implements GroupRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public GroupRepositoryImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Group> rowMapper = (rs, rowNum) -> new Group(
            rs.getObject("id", UUID.class),
            rs.getInt("course_number"),
            rs.getInt("group_number")
    );

    @Override
    public List<Group> getAll() {
        var sql = """
                SELECT id, course_number, group_number
                FROM groups_table
                """;
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Group create(Group group) {
        var sql = """
                INSERT INTO groups_table (id, course_number, group_number)
                VALUES (:id::UUID, :courseNumber, :groupNumber)
                """;
        var params = Map.of(
                "id", group.getId(),
                "courseNumber", group.getCourseNumber(),
                "groupNumber", group.getGroupNumber()
        );
        jdbcTemplate.update(sql, params);
        return group;
    }

    @Override
    public boolean delete(UUID id) {
        var sql = "DELETE FROM groups_table WHERE id = :id::UUID";
        var rows = jdbcTemplate.update(sql, Map.of("id", id));
        return rows > 0;
    }

    @Override
    public Optional<Group> getById(UUID id) {
        var sql = """
                SELECT id, course_number, group_number
                FROM groups_table
                WHERE id = :id::UUID
                """;
        return jdbcTemplate.query(sql, Map.of("id", id), rowMapper)
                .stream()
                .findAny();
    }
}