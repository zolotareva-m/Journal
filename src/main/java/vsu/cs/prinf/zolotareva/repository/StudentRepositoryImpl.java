package vsu.cs.prinf.zolotareva.repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import vsu.cs.prinf.zolotareva.model.Student;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public StudentRepositoryImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Student> rowMapper = (rs, rowNum) -> new Student(
            rs.getObject("id", UUID.class),
            rs.getObject("group_id", UUID.class),
            rs.getString("last_name"),
            rs.getString("first_name"),
            rs.getBoolean("task1_done"),
            rs.getBoolean("task2_done"),
            rs.getBoolean("task3_done")
    );

    @Override
    public List<Student> getAll() {
        var sql = "SELECT * FROM students_table";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Student create(Student student) {
        var sql = """
                INSERT INTO students_table
                (id, group_id, last_name, first_name, task1_done, task2_done, task3_done)
                VALUES (:id::UUID, :groupId::UUID, :lastName, :firstName,
                        :task1Done, :task2Done, :task3Done)
                """;
        var params = Map.of(
                "id", student.getId(),
                "groupId", student.getGroupId(),
                "lastName", student.getLastName(),
                "firstName", student.getFirstName(),
                "task1Done", student.isTask1Done(),
                "task2Done", student.isTask2Done(),
                "task3Done", student.isTask3Done()
        );
        jdbcTemplate.update(sql, params);
        return student;
    }

    @Override
    public boolean delete(UUID id) {
        var sql = "DELETE FROM students_table WHERE id = :id::UUID";
        var rows = jdbcTemplate.update(sql, Map.of("id", id));
        return rows > 0;
    }

    @Override
    public Optional<Student> getById(UUID id) {
        var sql = "SELECT * FROM students_table WHERE id = :id::UUID";
        return jdbcTemplate.query(sql, Map.of("id", id), rowMapper)
                .stream()
                .findAny();
    }

    @Override
    public List<Student> findByGroupId(UUID groupId) {
        var sql = """
            SELECT id, group_id, last_name, first_name, task1_done, task2_done, task3_done
            FROM students_table
            WHERE group_id = :groupId::UUID
            """;
        return jdbcTemplate.query(sql, Map.of("groupId", groupId), rowMapper);
    }
}