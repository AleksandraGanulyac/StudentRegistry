import java.util.ArrayList;

public class StudentRegistry {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, int age, String group, double gpa){
        Student student = new Student(name, age, group, gpa);
        students.add(student);
    }

    public void getStudents(){
         for(Student student : students){
             System.out.println(student.getStudent());
         }
    }
}
