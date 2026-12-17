public class Student {

    private int ID;
    private String name;
    private int age;
    private String group;
    private double gpa;
    private int[] grades;

    Student(String name, int age, String group, int[] grades){
        this.name = name;
        this.age = age;
        this.group = group;
        setGrades(grades);
        gpa = countGpa();
    }

    public String getStudent(){
        return ID + " " + name + " " + age + " " + group + " " + gpa;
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

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getID() {
        return ID;
    }

    public void setGrades(int[] grades){
        this.grades = grades;
        gpa = countGpa();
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
