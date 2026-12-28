package vsu.cs.prinf.zolotareva.repository;

import vsu.cs.prinf.zolotareva.model.Student;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentRepository {

    Student create(Student student);

    boolean delete(UUID id);

    Optional<Student> getById(UUID id);

    List<Student> getAll();

    List<Student> findByGroupId(UUID groupId);
}