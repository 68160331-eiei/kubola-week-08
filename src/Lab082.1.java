import java.util.Scanner;

public class Lab08 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // ประกาศ Array สำหรับเก็บข้อมูลนักเรียน 2 คน
        int[] id = new int[2];
        String[] firstName = new String[2];
        String[] lastName = new String[2];
        int[] mid = new int[2];
        int[] fin = new int[2];
        int[] hw = new int[2];
        int[] total = new int[2];
        String[] grade = new String[2];

        // ส่วนที่ 1: รับข้อมูล (Input)
        for (int i = 0; i < 2; i++) {
            System.out.println("Student #" + (i + 1));

            System.out.print("Enter ID : ");
            id[i] = s.nextInt();
            s.nextLine(); // clear buffer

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

            System.out.println();
        }

        // ส่วนที่ 2: แสดงผลรายงาน (Output)
        System.out.println("--------------------------GRADE REPORT--------------------------");

        for (int i = 0; i < 2; i++) {
            System.out.println("Student #" + (i + 1));
            System.out.println("Student ID : " + id[i]);
            System.out.println("Student Name : " + firstName[i] + " " + lastName[i]);
            System.out.println("Midterm Score : " + mid[i]);
            System.out.println("Final Score : " + fin[i]);
            System.out.println("Homework Score : " + hw[i]);
            System.out.println("--------------------------------------------------");
            System.out.println("Total Score : " + total[i]);
            System.out.println("Grade : " + grade[i]);
            System.out.println("--------------------------------------------------");
        }
    }
}