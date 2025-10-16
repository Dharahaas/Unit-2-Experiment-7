package Unit2Exp7;
import java.sql.*;
import java.util.*;

public class partb {
    static final String URL = "jdbc:mysql://localhost:3306/your_database";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            while (true) {
                System.out.println("1.Insert Product");
                System.out.println("2.View Products");
                System.out.println("3.Update Product");
                System.out.println("4.Delete Product");
                System.out.println("5.Exit");
                System.out.print("Enter choice:");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter name:");
                        String name = sc.next();
                        System.out.print("Enter price:");
                        double price = sc.nextDouble();
                        PreparedStatement ps1 = con.prepareStatement("INSERT INTO product(name, price) VALUES(?, ?)");
                        ps1.setString(1, name);
                        ps1.setDouble(2, price);
                        ps1.executeUpdate();
                        System.out.println("Product Added");
                        break;
                    case 2:
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM product");
                        while (rs.next()) {
                            System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getDouble("price"));
                        }
                        break;
                    case 3:
                        System.out.print("Enter id:");
                        int id = sc.nextInt();
                        System.out.print("Enter new price:");
                        double newPrice = sc.nextDouble();
                        PreparedStatement ps2 = con.prepareStatement("UPDATE product SET price=? WHERE id=?");
                        ps2.setDouble(1, newPrice);
                        ps2.setInt(2, id);
                        ps2.executeUpdate();
                        System.out.println("Product Updated");
                        break;
                    case 4:
                        System.out.print("Enter id:");
                        int did = sc.nextInt();
                        PreparedStatement ps3 = con.prepareStatement("DELETE FROM product WHERE id=?");
                        ps3.setInt(1, did);
                        ps3.executeUpdate();
                        System.out.println("Product Deleted");
                        break;
                    case 5:
                        System.exit(0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
