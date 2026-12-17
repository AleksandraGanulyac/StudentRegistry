public class Main {
    public static void main(String[] args){

        Student student1 = new Student("Aleksandra", 17, "ISP-2.2", 5.0);
        Student student2 = new Student("Darina", 17, "ISP-2.2", 4.9);
        Student student3 = new Student("Viktoria", 17, "ISP-2.2", 4.7);

        System.out.println(student1.getStudent());
        System.out.println(student2.getStudent());
        System.out.println(student3.getStudent());

        student1.setGpa(6.0);
        student2.setGpa(5.0);
        student3.setGpa(4.9);

        System.out.println(student1.getStudent());
        System.out.println(student2.getStudent());
        System.out.println(student3.getStudent());
    }
}
