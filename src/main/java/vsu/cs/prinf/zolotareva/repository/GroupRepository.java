package vsu.cs.prinf.zolotareva.repository;

import vsu.cs.prinf.zolotareva.model.Group;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GroupRepository {

    Group create(Group group);

    boolean delete(UUID id);

    Optional<Group> getById(UUID id);

    List<Group> getAll();
}