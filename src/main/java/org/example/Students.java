package org.example;

public class Students {
    int id;
    String name;


    Students(String newName, int newId){
        this.id = newId;
        this.name = newName;

    }

    public String getName(){
        return name;
    }

    public int getId(){
        return id;
    }

    public class Student extends Students{

        public Student(String name, int id){
            super(name, id);
        }
    }
}
