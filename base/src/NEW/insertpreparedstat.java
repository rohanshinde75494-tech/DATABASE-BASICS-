package NEW;
import java.sql.*;
public class insertpreparedstat {
    private static final String url ="jdbc:mysql://localhost:3306/newst";
    private static final String username="root";
    private static final String password ="Rohan2096";
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        try{
             Connection conn=DriverManager.getConnection(url,username,password);
             String query="INSERT INTO newstudent(name,age,marks) VALUES(?,?,?)";
             PreparedStatement ps=conn.prepareStatement(query);
             ps.setString(1,"sagar");
             ps.setInt(2,30);
             ps.setDouble(3,85.1);
             int ra=ps.executeUpdate();
             if(ra>0)
             {
                System.out.println("Data inserted");
             }
             else{
                System.out.println("Data not inserted");
             }
        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
