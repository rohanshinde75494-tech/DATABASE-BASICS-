package NEW;
import java.sql.*;
public class insertnew {
    private static final String url="jdbc:mysql://localhost:3306/newst";
    private static final String username ="root";
    private static final String password ="Rohan2096";

    
    public static void main(String[] args) {
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        try{
            Connection conn=DriverManager.getConnection(url,username,password);
            Statement stat =conn.createStatement();
            String query =String.format("INSERT INTO newst(name,age,id) ")
        }
    }
}
