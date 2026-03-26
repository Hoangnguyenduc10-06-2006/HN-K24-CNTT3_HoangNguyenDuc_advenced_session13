package demo_knowleage;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connection {
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/jdbc_JAVA_ADVNACED_SESION13?createDatabaseIfNotExist=true";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "Hoangduc2006";


    public static java.sql.Connection openConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("không biết");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Lỗi SQL : kêết nối thất bại");
            e.printStackTrace();
        }
        return null;
    }
}