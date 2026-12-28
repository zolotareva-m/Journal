package vsu.cs.prinf.zolotareva.model;

import java.util.UUID;

public class Student {

    private UUID id;
    private UUID groupId;
    private String lastName;
    private String firstName;
    private boolean task1Done;
    private boolean task2Done;
    private boolean task3Done;

    public Student() {
    }

    public Student(UUID id, UUID groupId, String lastName, String firstName,
                   boolean task1Done, boolean task2Done, boolean task3Done) {
        this.id = id;
        this.groupId = groupId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.task1Done = task1Done;
        this.task2Done = task2Done;
        this.task3Done = task3Done;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getGroupId() {
        return groupId;
    }

    public void setGroupId(UUID groupId) {
        this.groupId = groupId;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public boolean isTask1Done() {
        return task1Done;
    }

    public void setTask1Done(boolean task1Done) {
        this.task1Done = task1Done;
    }

    public boolean isTask2Done() {
        return task2Done;
    }

    public void setTask2Done(boolean task2Done) {
        this.task2Done = task2Done;
    }

    public boolean isTask3Done() {
        return task3Done;
    }

    public void setTask3Done(boolean task3Done) {
        this.task3Done = task3Done;
    }
}