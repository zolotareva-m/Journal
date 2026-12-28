package vsu.cs.prinf.zolotareva.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vsu.cs.prinf.zolotareva.api.CreateStudentRequest;
import vsu.cs.prinf.zolotareva.exception.StudentNotFoundException;
import vsu.cs.prinf.zolotareva.model.Student;
import vsu.cs.prinf.zolotareva.service.JournalService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final JournalService journalService;

    public StudentController(JournalService journalService) {
        this.journalService = journalService;
    }

    @PostMapping
    public Student create(@RequestBody CreateStudentRequest request) {
        return journalService.createStudent(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") UUID id) {
        journalService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable("id") UUID id) {
        return journalService.getStudentById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @GetMapping("/by-group/{groupId}")
    public List<Student> getByGroup(@PathVariable("groupId") UUID groupId) {
        return journalService.getStudentsByGroup(groupId);
    }
}