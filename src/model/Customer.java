package model;

public class Customer {
    private String name;
    private int persons;

    public Customer(String name, int persons) {
        this.name = name;
        this.persons = persons;
    }

    public String getName() {
        return name;
    }

    public int getPersons() {
        return persons;
    }
}