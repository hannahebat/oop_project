/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentacademictaskmanagementsystemapp;

/**
 *
 * @author hanna
 */
public class Subject {
    private String subjectCOde;
    private String subjectName;
    private String lecturerName;

    public Subject(String subjectCOde, String subjectName, String lecturerName) {
        this.subjectCOde = subjectCOde;
        this.subjectName = subjectName;
        this.lecturerName = lecturerName;
    }

    public String getSubjectCOde() {
        return subjectCOde;
        
    }

    public void setSubjectCOde(String subjectCOde) {
        this.subjectCOde = subjectCOde;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }
    
    public String toString(){
        //tasiap
    }
}
