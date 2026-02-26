public class Lab08 {
    public static void main(String[] args) {
        // ประกาศ Array สำหรับเก็บนิสิต 10 คน
        Student s[] = new Student[10];

        // ลูปสำหรับรับข้อมูลและคำนวณ
        for (int i = 0; i < 10; i++) {
            System.out.println("Student #" + (i + 1));
            s[i] = new Student(); // สร้าง Object ใหม่ในแต่ละช่องของ Array
            s[i].readData();
            s[i].findTotal();
            s[i].computeGrade();
            System.out.println();
        }

        // ลูปสำหรับแสดงผลรายงานทั้งหมด
        System.out.println("\n---------- GRADE REPORT ----------");
        for (int i = 0; i < 10; i++) {
            s[i].showReport();
        }
    }
}