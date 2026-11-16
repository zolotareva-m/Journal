package vsu.cs.prinf.zolotareva.repository;

import vsu.cs.prinf.zolotareva.model.Student;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

public class StudentInMemoryRepository implements StudentRepository{
    private final Map<UUID, Student> data = new HashMap<>();

    @Override
    public Student create(Student student){
        data.put(student.id(), student);
        return student;
    }

    @Override
    public boolean delete(UUID id){
        return data.remove(id) != null;
    }

    public Optional<Student> getById(UUID id){
        return Optional.ofNullable(data.get(id));
    }

    public List<Student> list(){
        return new ArrayList<>(data.values());
    }

    @Override
    public List<Student> findByGroupId(UUID groupId){
        return data.values().stream().filter(s -> s.groupId().equals(groupId)).toList();
    }

    @Override
    public void deleteByGroupId(UUID groupId){
        List<UUID> toDelete = data.values().stream().filter(s -> s.groupId().equals(groupId)).map(Student::id).toList();

        for (UUID id : toDelete){
            data.remove(id);
        }
    }
}
