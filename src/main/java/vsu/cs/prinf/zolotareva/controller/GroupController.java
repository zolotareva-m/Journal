package vsu.cs.prinf.zolotareva.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vsu.cs.prinf.zolotareva.api.CreateGroupRequest;
import vsu.cs.prinf.zolotareva.exception.GroupNotFoundException;
import vsu.cs.prinf.zolotareva.model.Group;
import vsu.cs.prinf.zolotareva.service.JournalService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/groups")
public class GroupController {

    private final JournalService journalService;

    public GroupController(JournalService journalService) {
        this.journalService = journalService;
    }

    @GetMapping("/all")
    public List<Group> getAll() {
        return journalService.getAllGroups();
    }

    @PostMapping
    public Group create(@RequestBody CreateGroupRequest request) {
        return journalService.createGroup(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") UUID id) {
        journalService.deleteGroup(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public Group getById(@PathVariable("id") UUID id) {
        return journalService.getGroupById(id)
                .orElseThrow(() -> new GroupNotFoundException(id));
    }
}