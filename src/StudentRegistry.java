import java.util.ArrayList;

public class StudentRegistry {
    private ArrayList<Student> students = new ArrayList<>();
    int nextID = 1;

    public void addStudent(String name, int age, String group, int[] grades){
        Student student = new Student(name, age, group, grades);
        student.setID(nextID);
        nextID++;
        students.add(student);

    }

    public void getStudents(){
         for(Student student : students){
             System.out.println(student.getStudent());
         }
    }

    public void searchStudent(int ID){
         if(ID == 0){
             System.out.println("ID не может быть равен 0");
             return ;
         }
        for(Student student : students){
            if(student.getID() == ID){
                System.out.println(student.getStudent());
                return;
            }
        }

    }
}
