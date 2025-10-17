package org.example;

public class Lecturer {

    private final int id;
    private final String name;
    private final String email;

    public Lecturer(int newId, String newName, String newEmail ){
        this.id = newId;
        this.name = newName;
        this.email = newEmail;

    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }
}
