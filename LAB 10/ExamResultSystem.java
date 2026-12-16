import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for Absent): ");
        int inputMarks = sc.nextInt();

        Student s = new Student(usn, name, inputMarks);
        s.display();

        sc.close();
        System.out.println("Name:Anirudh Kalekar");
        System.out.println("USN:1WA25CS035");
    }
}

class Student {
    String usn;
    String name;
    Integer marks;
    Result status;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
        calculateResult();
    }

    void calculateResult() {
        int m = this.marks;

        if (m == -1) {
            this.status = Result.ABSENT;
        } else if (m >= 40) {
            this.status = Result.PASS;
        } else {
            this.status = Result.FAIL;
        }
    }

    void display() {
        int finalMarks = this.marks;

        System.out.println("\n--- Student Result ---");
        System.out.println("USN    : " + usn);
        System.out.println("Name   : " + name);
        System.out.println("Marks  : " + (finalMarks == -1 ? "N/A" : finalMarks));
        System.out.println("Status : " + status);
    }
}
