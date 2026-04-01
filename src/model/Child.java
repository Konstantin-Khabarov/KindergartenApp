package model;

public class Child {
    private static int counter = 1;
    private final int id;
    private String fullName;
    private String gender;
    private int age;

    public Child(String fullName, String gender, int age) {
        this.id = counter++;
        this.fullName = fullName;
        this.gender = gender;
        this.age = age;
    }

    public Child(int id, String fullName, String gender, int age) {
        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.age = age;
        if (id >= counter) counter = id + 1;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("  • [ID: %d] %s (%s, %d лет)", id, fullName, gender, age);
    }
}