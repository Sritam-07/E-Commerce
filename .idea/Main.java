import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final String url = "jdbc:mysql://localhost:3306/e_commerce";
    private static final String username  = "root";
    private static final String pass = "SritamMySQL007@";
    static Connection connection;

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        try{
            connection = DriverManager.getConnection(url,username,pass);
            System.out.println("Connection Established...");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        Scanner sc = new Scanner(System.in);
        Product p = new Product();

        while(true){
            System.out.println("1. Show all Details");
            System.out.println("2. Insert");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();

            switch (ch){
                case 1:
                    p.show_product_details(connection);
                    break;
                case 2:
                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Wrong choice! Try again.");
            }
        }
    }
}
