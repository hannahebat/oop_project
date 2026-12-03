/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentacademictaskmanagementsystemapp;

/**
 *
 * @author hanna
 */
public class Student {
    /* This section was done and discussed during the first meeting on Phase 2 
    Lead: Qahyra 'Azmi CB25115
    Supporting Members: - Sofea Maisarah CB25038
                        - Anis Syafiqa CB25118*/
    
    private String studentID;
    private String name;
    private Task[] task;
    private int taskCount;
    private Subject[] subject;
    

    public Student(String studentID, String name, Task[] task, int taskCount, Subject[] subject) {
        this.studentID = studentID;
        this.name = name;
        this.task = task;
        this.taskCount = taskCount;
        this.subject = subject;
    }
    
    
    
}
