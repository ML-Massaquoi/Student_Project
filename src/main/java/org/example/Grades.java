package org.example;
import org.example.Modules;
import org.example.Students;

public class Grades {
    private final Students Students;
    private final Modules Modules;
    private final String gradeLevel;

    public Grades(Students new_Student, Modules new_Module, String new_gradeLevel ){
        this.Modules = new_Module;
        this.Students = new_Student;
        this.gradeLevel = new_gradeLevel;
    }

    public Students getStudents(){
        return Students ;
    }

    public Modules getModules(){
        return Modules;
    }

    public String get_gradeLevel(){
        return gradeLevel;
    }


}
