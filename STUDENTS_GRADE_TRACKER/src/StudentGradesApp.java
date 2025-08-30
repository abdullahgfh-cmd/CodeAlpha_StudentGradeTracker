import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private double marks;
    private String grade;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
        this.grade = decideGrade(marks);  // grade decided automatically
    }

    // function to decide grade on basis of marks
    private String decideGrade(double m) {
        if (m >= 90) return "A+";
        else if (m >= 80) return "A";
        else if (m >= 70) return "B";
        else if (m >= 60) return "C";
        else if (m >= 50) return "D";
        else return "F";
    }

    public String getName() { return name; }
    public double getMarks() { return marks; }
    public String getGrade() { return grade; }
}

class GradeManager {
    private ArrayList<Student> studList = new ArrayList<>();

    // adding new student
    public void addStudent(String name, double marks) {
        studList.add(new Student(name, marks));
    }

    // calculate average
    public double calcAverage() {
        if (studList.isEmpty()) return 0;
        double sum = 0;
        for (Student s : studList) sum += s.getMarks();
        return sum / studList.size();
    }

    // find highest marks
    public double findHighest() {
        if (studList.isEmpty()) return 0;
        double high = studList.get(0).getMarks();
        for (Student s : studList) {
            if (s.getMarks() > high) high = s.getMarks();
        }
        return high;
    }

    // find lowest marks
    public double findLowest() {
        if (studList.isEmpty()) return 0;
        double low = studList.get(0).getMarks();
        for (Student s : studList) {
            if (s.getMarks() < low) low = s.getMarks();
        }
        return low;
    }

    // print report of all students
    public void showReport() {
        System.out.println("\n----- Student Report -----");
        for (Student s : studList) {
            System.out.println("Name: " + s.getName() +
                    " | Marks: " + s.getMarks() +
                    " | Grade: " + s.getGrade());
        }
        System.out.println("--------------------------");
        System.out.println("Average: " + calcAverage());
        System.out.println("Highest: " + findHighest());
        System.out.println("Lowest: " + findLowest());
    }
}

public class StudentGradesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GradeManager gm = new GradeManager();

        while (true) {
            System.out.println("\n=== Student Grade Menu ===");
            System.out.println("1. Add Student");
            System.out.println("2. Show Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (ch == 1) {
                System.out.print("Enter student name: ");
                String nm = sc.nextLine();

                System.out.print("Enter marks (0-100): ");
                double mk = sc.nextDouble();

                gm.addStudent(nm, mk);
                System.out.println("Student record saved!");

            } else if (ch == 2) {
                gm.showReport();

            } else if (ch == 3) {
                System.out.println("Program closed!");
                break;

            } else {
                System.out.println("Invalid input, try again...");
            }
        }
        sc.close();
    }
}
