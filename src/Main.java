public class Main {
    public static void main(String[] args){

        StudentRegistry studentRegistry = new StudentRegistry();

        studentRegistry.addStudent("Aleksandra", 17, "ISP-2.2", new int[]{5, 5, 5, 5});
        studentRegistry.addStudent("Darina", 18, "ISP-2.3", new int[]{5,4,5,3});
        studentRegistry.getStudents();
    }
}
