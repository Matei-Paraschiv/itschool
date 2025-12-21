package session10;

import javax.swing.plaf.SeparatorUI;
import java.util.ArrayList;

public class Student {

    private String name;
    private int id;
    private int grade;
    private float averageGrade;

    private float sumaGrades = 0;
    private float numberOfGrades = 0;

    public Student(String name, int id){
        this.name = name;
        this.id = id;
    }

    public void addGrade(int grade){
        this.grade = grade;

        sumaGrades = sumaGrades + grade;
        numberOfGrades ++;

        getAverageGrade();
    }

    public float getAverageGrade(){
        this.averageGrade = sumaGrades / numberOfGrades;

        return averageGrade;
    }

    public void printStudent(){
        System.out.println("Student: " + this.name +
                " | ID: " + this.id +
                " | Last Grade: " + this.grade +
                " | Grades Average: " + this.averageGrade);
    }
}



class MainStudent{
    public static void main(String[] args) {
        ArrayList <Student> gradebook = new ArrayList<>();

        Student s1 = new Student("Marcel", 1);
        Student s2 = new Student("Ionel", 2);
        Student s3 = new Student("Marc", 3);

        s1.addGrade(9);
        s1.addGrade(10);
        s1.addGrade(7);

        s2.addGrade(5);
        s2.addGrade(8);
        s2.addGrade(10);

        s3.addGrade(7);
        s3.addGrade(10);

        //adding the students to the arraylist
        gradebook.add(s1);
        gradebook.add(s2);
        gradebook.add(s3);

        for (Student student : gradebook){
            student.printStudent();
        }
    }
}
