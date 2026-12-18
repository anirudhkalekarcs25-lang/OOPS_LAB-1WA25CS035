import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Student {
    private final String usn;
    private final String name;
    private final String branch;
    private final double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    @Override
    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class Main {
    private final List<Student> studentList = new ArrayList<>();
    private final Map<String, Student> studentMap = new HashMap<>();

    public void registerStudent(String usn, String name, String branch, double cgpa) {
        if (studentMap.containsKey(usn)) {
            System.out.println("Student with USN '" + usn + "' is already registered.");
            return;
        }
        Student s = new Student(usn, name, branch, cgpa);
        studentList.add(s);
        studentMap.put(usn, s);
        System.out.println("Registered successfully: " + s);
    }

    public void searchByUsn(String usn) {
        Student s = studentMap.get(usn);
        if (s != null) {
            System.out.println("Found -> " + s);
        } else {
            System.out.println("No student found with USN '" + usn + "'.");
        }
    }

    public void removeByUsn(String usn) {
        Student removed = studentMap.remove(usn);
        if (removed == null) {
            System.out.println("No student found with USN '" + usn + "' to remove.");
            return;
        }
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            if (it.next().getUsn().equals(usn)) {
                it.remove();
                break;
            }
        }
        System.out.println("Removed record for USN '" + usn + "'.");
    }

    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No registered students.");
            return;
        }
        System.out.println("\n--- Registered Students ---");
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    public static void main(String[] args) {
        Main system = new Main();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Register  2. Search by USN  3. Remove by USN  4. Display All  5. Exit");
            System.out.print("Choice: ");

            if (!sc.hasNextInt()) break;
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().trim();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine().trim();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();
                    system.registerStudent(usn, name, branch, cgpa);
                }
                case 2 -> {
                    System.out.print("Enter USN to search: ");
                    system.searchByUsn(sc.nextLine().trim());
                }
                case 3 -> {
                    System.out.print("Enter USN to remove: ");
                    system.removeByUsn(sc.nextLine().trim());
                }
                case 4 -> system.displayAllStudents();
                case 5 -> {
                    sc.close();
                    System.out.println("Name:Anirudh Kalekar");
                    System.out.println("USN:1WA25CS035");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        sc.close();
        System.out.println("Name:Anirudh Kalekar");
        System.out.println("USN:1WA25CS035");
    }
}
