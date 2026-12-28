package vsu.cs.prinf.zolotareva.model;

import java.util.UUID;

public class Group {

    private UUID id;
    private int courseNumber;
    private int groupNumber;

    public Group() {
    }

    public Group(UUID id, int courseNumber, int groupNumber) {
        this.id = id;
        this.courseNumber = courseNumber;
        this.groupNumber = groupNumber;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getCourseNumber() {
        return courseNumber;
    }

    public void setCourseNumber(int courseNumber) {
        this.courseNumber = courseNumber;
    }

    public int getGroupNumber() {
        return groupNumber;
    }

    public void setGroupNumber(int groupNumber) {
        this.groupNumber = groupNumber;
    }
}