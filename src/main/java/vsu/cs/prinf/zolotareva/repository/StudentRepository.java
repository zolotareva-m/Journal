package vsu.cs.prinf.zolotareva.repository;

import vsu.cs.prinf.zolotareva.model.Student;

import java.util.List;
import java.util.UUID;

public interface StudentRepository {
    Student create(Student student);
    boolean delete(UUID id);
    List<Student> findByGroupId(UUID groupId);
    void deleteByGroupId(UUID groupId);
}
