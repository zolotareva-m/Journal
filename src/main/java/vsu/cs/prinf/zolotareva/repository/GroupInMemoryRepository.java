package vsu.cs.prinf.zolotareva.repository;

import vsu.cs.prinf.zolotareva.model.Group;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

public class GroupInMemoryRepository implements GroupRepository{
    private final  Map<UUID, Group> data = new HashMap<>();

    @Override
    public Group create(Group group){
        data.put(group.id(), group);
        return group;
    }

    @Override
    public boolean delete(UUID id){
        return data.remove(id) != null;
    }

    @Override
    public Optional<Group> getById(UUID id){
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Group> list(){
        return new ArrayList<>(data.values());
    }
}
