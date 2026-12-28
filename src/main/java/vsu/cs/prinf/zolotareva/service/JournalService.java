package vsu.cs.prinf.zolotareva.service;

import vsu.cs.prinf.zolotareva.api.CreateGroupRequest;
import vsu.cs.prinf.zolotareva.api.CreateStudentRequest;
import vsu.cs.prinf.zolotareva.exception.EmptyNameException;
import vsu.cs.prinf.zolotareva.exception.GroupNotFoundException;
import vsu.cs.prinf.zolotareva.exception.StudentNotFoundException;
import vsu.cs.prinf.zolotareva.model.Group;
import vsu.cs.prinf.zolotareva.model.Student;
import vsu.cs.prinf.zolotareva.repository.GroupRepository;
import vsu.cs.prinf.zolotareva.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class JournalService {

    private final GroupRepository groupRepo;
    private final StudentRepository studentRepo;

    public JournalService(GroupRepository groupRepo, StudentRepository studentRepo) {
        this.groupRepo = groupRepo;
        this.studentRepo = studentRepo;
    }

    public Group createGroup(CreateGroupRequest request) {
        Group group = new Group(
                UUID.randomUUID(),
                request.getCourseNumber(),
                request.getGroupNumber()
        );
        return groupRepo.create(group);
    }

    public void deleteGroup(UUID groupId) {
        if (!groupRepo.delete(groupId)) {
            throw new GroupNotFoundException(groupId);
        }
    }

    public List<Group> getAllGroups() {
        return groupRepo.getAll();
    }

    public Optional<Group> getGroupById(UUID groupId) {
        return groupRepo.getById(groupId);
    }

    public Student createStudent(CreateStudentRequest request) {
        if (request.getLastName() == null || request.getLastName().isBlank()
                || request.getFirstName() == null || request.getFirstName().isBlank()) {
            throw new EmptyNameException();
        }
        if (groupRepo.getById(request.getGroupId()).isEmpty()) {
            throw new GroupNotFoundException(request.getGroupId());
        }

        Student student = new Student(
                UUID.randomUUID(),
                request.getGroupId(),
                request.getLastName(),
                request.getFirstName(),
                false, false, false
        );
        return studentRepo.create(student);
    }

    public void deleteStudent(UUID studentId) {
        if (!studentRepo.delete(studentId)) {
            throw new StudentNotFoundException(studentId);
        }
    }

    public List<Student> getStudentsByGroup(UUID groupId) {
        if (groupRepo.getById(groupId).isEmpty()) {
            throw new GroupNotFoundException(groupId);
        }
        return studentRepo.findByGroupId(groupId);
    }

    public Optional<Student> getStudentById(UUID id) {
        return studentRepo.getById(id);
    }
}