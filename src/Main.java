public class Main {
    public static void main(String[] args){

        StudentRegistry studentRegistry = new StudentRegistry();

        //studentRegistry.addStudent("Aleksandra", 17, "ISP-2.2", new int[]{5, 5, 5, 5});
        //studentRegistry.addStudent("Darina", 18, "ISP-2.3", new int[]{});
        Student student = new Student("Aleksandra", 17, "ISP-2.2", new int[]{5, 5, 5, 5});
        System.out.println(student.getStudent());

        student.setGrades(new int[]{4,5});
        System.out.println(student.getStudent());
    }
}
