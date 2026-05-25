package org.example.pojos;

public class Student {
    private String id;
    private String firstName;
    private String lastName;
    private int marks;

    public Student() {
    }

    public Student(String first_name, String last_name, int marks) {
        super();
        this.firstName = firstName;
        this.lastName = lastName;
        this.marks = marks;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}