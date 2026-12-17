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

    //У студента может поменяться средний балл
    public void setGpa(double gpa) {
        if(gpa > 0){
            this.gpa = gpa;
        }
    }
}
