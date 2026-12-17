public class Student {

    private String name;
    private int age;
    private String group;
    private double gpa;

    Student(String name, int age, String group, double gpa){
        this.name = name;
        this.age = age;
        this.group = group;
        this.gpa = gpa;
    }

    public String getStudent(){
        return name + " " + age + " " + group + " " + gpa;
    }
}
