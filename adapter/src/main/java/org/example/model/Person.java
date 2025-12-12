package org.example.model;

public class Person {
    private String Name;
    private String LastName;
    private Integer Age;

    public Person() {
    }

    public Person(String name, String lastName, Integer age) {
        Name = name;
        LastName = lastName;
        Age = age;
    }

    public String getName() {
        return Name;
    }

    public String getLastName() {
        return LastName;
    }

    public Integer getAge() {
        return Age;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public void setAge(Integer age) {
        Age = age;
    }

    @Override
    public String toString() {
        return "\n" + Name + " " + LastName + " " + Age + "\n";
    }
}
