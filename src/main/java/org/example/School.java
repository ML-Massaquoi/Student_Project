package org.example;

import java.util.*;
public class School {

private final List<Lecturer> Lecturer = new ArrayList<>();
private final List<Modules> Modules = new ArrayList<>();
private final List<Grades> Grades = new ArrayList<>();
private final List<Students> Students = new ArrayList<>();

    School(){
        Lecturer Lecturer_1 = new Lecturer(1, "Dr James", "drjames@gmail.com");
        Students Student_1 = new Students("Moses Massaquoi", 101);
        Modules Module_1 = new Modules("Java OOP", 101, Lecturer_1 );
        Grades Grade_1 = new Grades( Student_1, Module_1, "A");

        Lecturer Lecturer_2 = new Lecturer(1, "Dr James", "drjames@gmail.com");
        Students Student_2 = new Students("Moses Massaquoi", 101);
        Modules Module_2 = new Modules("Java OOP", 101, Lecturer_1 );
        Grades Grade_2 = new Grades( Student_1, Module_1, "A");

        Lecturer.add(Lecturer_1);
        Students.add(Student_1);
        Modules.add(Module_1);
        Grades.add(Grade_1);
//
//        Lecturer.add(Lecturer_2);
//        Students.add(Student_2);
//        Modules.add(Module_2);
//        Grades.add(Grade_2);
    }

    public List<Lecturer> getLecturer(){
        return Lecturer;
    }

    public List<Students> getStudents(){
        return Students;
    }

    public List<Modules> getModules(){
        return Modules;
    }

    public List<Grades> getGrades(){
        return Grades;
    }




}
