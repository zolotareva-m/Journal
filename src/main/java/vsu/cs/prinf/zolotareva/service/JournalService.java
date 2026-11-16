package vsu.cs.prinf.zolotareva.service;

import vsu.cs.prinf.zolotareva.exception.EmptyNameException;
import vsu.cs.prinf.zolotareva.exception.GroupNotFoundException;
import vsu.cs.prinf.zolotareva.exception.StudentNotFoundException;
import vsu.cs.prinf.zolotareva.model.Group;
import vsu.cs.prinf.zolotareva.model.Student;
import vsu.cs.prinf.zolotareva.repository.GroupRepository;
import vsu.cs.prinf.zolotareva.repository.StudentRepository;

import java.util.List;
import java.util.UUID;

public class JournalService {
    private final GroupRepository groupRepo;
    private final StudentRepository studentRepo;

    public JournalService(GroupRepository groupRepo, StudentRepository studentRepo){
        this.groupRepo = groupRepo;
        this.studentRepo = studentRepo;
    }

    public Group createGroup(int course, int number){
        Group group = new Group(UUID.randomUUID(), course, number);
        return groupRepo.create(group);
    }

    public boolean deleteGroup(UUID groupId){
        if (!groupRepo.delete(groupId)){
            throw new GroupNotFoundException(groupId);
        }
        studentRepo.deleteByGroupId(groupId);
        return true;
    }

    public List<Group> getAllGroups(){
        return groupRepo.list();
    }

    public Student createStudent(UUID groupId, String lastName, String firstName){
        if (lastName.isBlank() || firstName.isBlank()){
            throw new EmptyNameException();
        }
        if (groupRepo.getById(groupId).isEmpty()){
            throw new GroupNotFoundException(groupId);
        }
        Student student = new Student(UUID.randomUUID(), groupId, lastName, firstName, false, false, false);
        return studentRepo.create(student);
    }

    public void deleteStudent(UUID studentId){
        if (!studentRepo.delete(studentId)){
            throw new StudentNotFoundException(studentId);
        }
    }

    public List<Student> getStudentsByGroup(UUID groupId){
        if (groupRepo.getById(groupId).isEmpty()){
            throw new GroupNotFoundException(groupId);
        }
        return studentRepo.findByGroupId(groupId);
    }
}
