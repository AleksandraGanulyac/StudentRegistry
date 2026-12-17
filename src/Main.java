public class Main {
    public static void main(String[] args){

        StudentRegistry studentRegistry = new StudentRegistry();

        studentRegistry.addStudent("Aleksandra", 17, "ISP-2.2", 5.0);
        studentRegistry.addStudent("Darina", 18, "ISP-2.3", 4.9);
        studentRegistry.getStudents();
    }
}
