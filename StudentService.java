import java.io.*;
import java.util.*;

class StudentService {
    private final String FILE = "students.txt";

    // ADD
    public void addStudent(Student s) {
        try {
            FileWriter fw = new FileWriter(FILE, true);
            fw.write(s.toFileString() + "\n");
            fw.close();
            System.out.println("Student added!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // VIEW
    public void viewStudents() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;

            System.out.println("\n--- Student List ---");
            while ((line = br.readLine()) != null) {
                Student s = Student.fromFileString(line);
                s.display();
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No data found.");
        }
    }

    // SEARCH
    public void searchStudent(int id) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                Student s = Student.fromFileString(line);
                if (s.getId() == id) {
                    s.display();
                    found = true;
                }
            }

            if (!found) System.out.println("Student not found.");
            br.close();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // DELETE
    public void deleteStudent(int id) {
        try {
            File input = new File(FILE);
            File temp = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(input));
            BufferedWriter bw = new BufferedWriter(new FileWriter(temp));

            String line;
            while ((line = br.readLine()) != null) {
                Student s = Student.fromFileString(line);
                if (s.getId() != id) {
                    bw.write(line + "\n");
                }
            }

            br.close();
            bw.close();

            input.delete();
            temp.renameTo(input);

            System.out.println("Deleted successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // UPDATE
    public void updateStudent(int id, String newCourse) {
        try {
            File input = new File(FILE);
            File temp = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(input));
            BufferedWriter bw = new BufferedWriter(new FileWriter(temp));

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                Student s = Student.fromFileString(line);

                if (s.getId() == id) {
                    Student updated = new Student(id, s.toFileString().split(",")[1],
                            Integer.parseInt(s.toFileString().split(",")[2]), newCourse);

                    bw.write(updated.toFileString() + "\n");
                    found = true;
                } else {
                    bw.write(line + "\n");
                }
            }

            br.close();
            bw.close();

            input.delete();
            temp.renameTo(input);

            if (found)
                System.out.println("Updated successfully!");
            else
                System.out.println("Student not found.");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}