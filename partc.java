package Unit2Exp7;
import java.sql.*;
import java.util.*;

class Student {
    private int id;
    private String name;
    private String course;
    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
}

class StudentDAO {
    private Connection con;
    public StudentDAO(Connection con) {
        this.con = con;
    }
    public void addStudent(Student s) throws SQLException {
        PreparedStatement ps = con.prepareStatement("INSERT INTO student(name, course) VALUES(?, ?)");
        ps.setString(1, s.getName());
        ps.setString(2, s.getCourse());
        ps.executeUpdate();
    }
    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM student");
        while (rs.next()) {
            list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("course")));
        }
        return list;
    }
}

public class partc {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_database";
        String user = "root";
        String pass = "your_password";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            StudentDAO dao = new StudentDAO(con);
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.println("1.Add Student");
                System.out.println("2.View Students");
                System.out.println("3.Exit");
                System.out.print("Enter choice:");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter name:");
                        String name = sc.next();
                        System.out.print("Enter course:");
                        String course = sc.next();
                        dao.addStudent(new Student(0, name, course));
                        System.out.println("Student Added");
                        break;
                    case 2:
                        List<Student> list = dao.getAllStudents();
                        for (Student s : list) {
                            System.out.println(s.getId() + " " + s.getName() + " " + s.getCourse());
                        }
                        break;
                    case 3:
                        System.exit(0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
