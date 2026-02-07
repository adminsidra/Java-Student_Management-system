import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;
    String year;
    double marks;

    void display() {
        System.out.println("ID        : " + id);
        System.out.println("Name      : " + name);
        System.out.println("Department: " + department);
        System.out.println("Year      : " + year);
        System.out.println("Marks     : " + marks);
        System.out.println("---------------------------------");
    }
}public class Student_management {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n------ MENU ------");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Year: ");
        String year = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        String query =
                "INSERT INTO student VALUES (" +
                        id + ", '" + name + "', '" + dept + "', '" + year + "', " + marks + ")";

        DBUtils.executeUpdate(query);
        System.out.println("Student Added Successfully");
    }

    static void viewAllStudents() {
        try {
            ResultSet rs = DBUtils.executeQuery("SELECT * FROM student");
            while (rs.next()) {
                Student s = new Student();
                s.id = rs.getInt("ID");
                s.name = rs.getString("Name");
                s.department = rs.getString("Department");
                s.year = rs.getString("Year");
                s.marks = rs.getDouble("Marks");
                s.display();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        try {
            ResultSet rs = DBUtils.executeQuery(
                    "SELECT * FROM student WHERE ID=" + id);

            if (rs.next()) {
                Student s = new Student();
                s.id = rs.getInt("ID");
                s.name = rs.getString("Name");
                s.department = rs.getString("Department");
                s.year = rs.getString("Year");
                s.marks = rs.getDouble("Marks");
                s.display();
            } else {
                System.out.println("Student not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("New Name: ");
        String name = sc.nextLine();

        System.out.print("New Department: ");
        String dept = sc.nextLine();

        System.out.print("New Year: ");
        String year = sc.nextLine();

        System.out.print("New Marks: ");
        double marks = sc.nextDouble();

        String query =
                "UPDATE student SET " +
                        "Name='" + name + "', " +
                        "Department='" + dept + "', " +
                        "Year='" + year + "', " +
                        "Marks=" + marks +
                        " WHERE ID=" + id;

        DBUtils.executeUpdate(query);
        System.out.println("Student Updated Successfully");
    }

    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM student WHERE ID=" + id;
        DBUtils.executeUpdate(query);
        System.out.println("Student Deleted Successfully");
    }
}


// javac -cp ".;mysql-connector-j-8.3.0.jar" DBUtils.java Student_management.java
// java -cp ".;mysql-connector-j-8.3.0.jar" Student_management
