import java.util.Scanner;

public class Lab08 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = 10; // จำนวนนิสิต

        // ประกาศ Array สำหรับเก็บข้อมูลนิสิต 10 คน
        int[] id = new int[n];
        String[] firstName = new String[n];
        String[] lastName = new String[n];
        int[] mid = new int[n];
        int[] fin = new int[n];
        int[] hw = new int[n];
        int[] total = new int[n];
        String[] grade = new String[n];

        // ส่วนที่ 1: วนลูปรับข้อมูลนิสิต 10 คน
        for (int i = 0; i < n; i++) {
            System.out.println("Student #" + (i + 1));

            System.out.print("Enter ID : ");
            id[i] = s.nextInt();
            s.nextLine(); // เคลียร์ตัวขึ้นบรรทัดใหม่ใน buffer

            System.out.print("Enter Firstname : ");
            firstName[i] = s.nextLine();

            System.out.print("Enter Lastname : ");
            lastName[i] = s.nextLine();

            System.out.print("Enter Midterm Score : ");
            mid[i] = s.nextInt();

            System.out.print("Enter Final Score : ");
            fin[i] = s.nextInt();

            System.out.print("Enter Homework Score : ");
            hw[i] = s.nextInt();

            // คำนวณคะแนนรวมและตัดเกรด
            total[i] = mid[i] + fin[i] + hw[i];

            if (total[i] >= 80) grade[i] = "A";
            else if (total[i] >= 70) grade[i] = "B";
            else if (total[i] >= 60) grade[i] = "C";
            else if (total[i] >= 50) grade[i] = "D";
            else grade[i] = "F";

            System.out.println("------------------------------------");
        }

        // ส่วนที่ 2: แสดงผลรายงานข้อมูลนิสิตทั้งหมด
        System.out.println("\n========================== GRADE REPORT ==========================");
        System.out.printf("%-10s %-25s %-7s %-7s %-7s %-7s %-5s\n",
                "ID", "Name", "Mid", "Fin", "HW", "Total", "Grade");
        System.out.println("------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-10d %-25s %-7d %-7d %-7d %-7d %-5s\n",
                    id[i], (firstName[i] + " " + lastName[i]),
                    mid[i], fin[i], hw[i], total[i], grade[i]);
        }
        System.out.println("==================================================================");
    }
}