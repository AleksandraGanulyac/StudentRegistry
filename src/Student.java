import java.util.ArrayList;

public class Student {

    private String name;
    private int age;
    private String group;
    private double gpa;
    private int[] grades;

    Student(String name, int age, String group, int grades[]){
        this.name = name;
        this.age = age;
        this.group = group;
        this.grades = grades;
        gpa = countGpa();
    }

    public String getStudent(){
        return name + " " + age + " " + group + " " + gpa;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGroup() {
        return group;
    }

    public double getGpa() {
        return gpa;
    }

    //Студент может сменить группу
    public void setGroup(String group) {
        this.group = group;
    }

    //Расчет среднего балла
    private double countGpa(){
        double sum = 0;
        if(grades.length == 0){
            return 0;
        }
        for(int grade : grades){
            sum += grade;
        }

        return sum / grades.length;
    }
}
