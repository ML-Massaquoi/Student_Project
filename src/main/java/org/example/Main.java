package org.example;

public class Main {
    public static void main(String[] args) {

    School SchoolObj = new School();

    Lamda lamdaExp = (Exp) ->
        System.out.println("[INFO]: " + Exp );
        System.out.println("Welcome to Student Management System");

    Students Students = SchoolObj.getStudents().get(0);
    lamdaExp.performExp("Student: " + Students.getName()  );

    Lecturer Lecturer = SchoolObj.getLecturer().get(0);
    lamdaExp.performExp("Lecturer " + Lecturer.getName() + " :Email: " + Lecturer.getEmail() );

    Modules Modules = SchoolObj.getModules().get(0);
    lamdaExp.performExp("Module Name: " + Modules.getName() + " :taught by:  " + Lecturer.getName());

    Grades Grades = SchoolObj.getGrades().get(0);
    lamdaExp.performExp("Grades: " + Grades.get_gradeLevel());



    }
}