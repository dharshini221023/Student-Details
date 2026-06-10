// import java.util.Scanner;

// class Student {
//     String name;
//     int rollNo;
//     String department;
//     int mark1, mark2, mark3;

//     void getDetails() {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Name: ");
//         name = sc.nextLine();

//         System.out.print("Enter Roll No: ");
//         rollNo = sc.nextInt();
//         sc.nextLine();

//         System.out.print("Enter Department: ");
//         department = sc.nextLine();

//         System.out.print("Enter Mark 1: ");
//         mark1 = sc.nextInt();

//         System.out.print("Enter Mark 2: ");
//         mark2 = sc.nextInt();

//         System.out.print("Enter Mark 3: ");
//         mark3 = sc.nextInt();
//     }

//     void displayDetails() {
//         System.out.println("\nName: " + name);
//         System.out.println("Roll No: " + rollNo);
//         System.out.println("Department: " + department);
//     }
// }

// class Result extends Student {
//     int total;
//     double average;

//     void calculateTotal() {
//         total = mark1 + mark2 + mark3;
//     }

//     void calculateAverage() {
//         average = total / 3.0;
//     }

//     void displayResult() {
//         System.out.println("Total Marks: " + total);
//         System.out.println("Average: " + average);
//     }
// }

// public class StudentDetails {
//     public static void main(String[] args) {
//         Result r = new Result();

//         r.getDetails();
//         r.calculateTotal();
//         r.calculateAverage();

//         r.displayDetails();
//         r.displayResult();
//     }
// }

//Multiple student details 
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    String department;
    int mark1, mark2, mark3, mark4, mark5;

    void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        department = sc.nextLine();

        System.out.print("Enter Mark 1: ");
        mark1 = sc.nextInt();

        System.out.print("Enter Mark 2: ");
        mark2 = sc.nextInt();

        System.out.print("Enter Mark 3: ");
        mark3 = sc.nextInt();

        System.out.print("Enter Mark 4: ");
        mark4 = sc.nextInt();

        System.out.print("Enter Mark 5: ");
        mark5 = sc.nextInt();
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Department: " + department);

        System.out.println("Mark 1: " + mark1);
        System.out.println("Mark 2: " + mark2);
        System.out.println("Mark 3: " + mark3);
        System.out.println("Mark 4: " + mark4);
        System.out.println("Mark 5: " + mark5);
    }
}

class Result extends Student {
    int total;
    double average;

    void calculateTotal() {
        total = mark1 + mark2 + mark3 + mark4 + mark5;
    }

    void calculateAverage() {
        average = total / 5.0;
    }

    void displayResult() {
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Result[] students = new Result[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Details of Student " + (i + 1));

            students[i] = new Result();
            students[i].getDetails();
            students[i].calculateTotal();
            students[i].calculateAverage();
        }

        System.out.println("\n----- Student Details -----");

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            students[i].displayDetails();
            students[i].displayResult();
        }

        sc.close();
    }
}