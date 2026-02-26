public class Lab08 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.readData();
        s2.readData();

        s1.findTotal();
        s2.findTotal();

        s1.computeGrade();
        s2.computeGrade();

        s1.showReport();
        s2.showReport();
    }
}