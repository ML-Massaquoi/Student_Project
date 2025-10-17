package org.example;


public class Modules  {
    private final String Module_Name;
    private final int Module_Code;
    private final Lecturer Module_Lecturer;

    Modules(String new_Module_Name, int new_Module_Code, Lecturer new_Module_Lecture){
        this.Module_Name = new_Module_Name;
        this.Module_Code = new_Module_Code;
        this.Module_Lecturer = new_Module_Lecture;
    }

    public String getName(){
        return Module_Name;
    }

    public int getModule_Code(){
        return Module_Code;
    }

    public Lecturer getModule_Lecturer(){
        return Module_Lecturer;
    }

}
