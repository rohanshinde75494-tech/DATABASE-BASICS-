package NEW;
import java.sql.*;

public class newbasic

 {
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
        try {
          Connection conn=DriverManager.getConnection(url,username,password);
             Statement stat=conn.createStatement();
             String query="SELECT * FROM newstudent";
             ResultSet rs=stat.executeQuery(query);
            while(rs.next())
            {
               int id= rs.getInt("id");
               String name=rs.getString("name");
               int age =rs.getInt("age");
               double marks=rs.getDouble("marks");
               System.out.println(id);
               System.out.println(name);
               System.out.println(age);
               System.out.println(marks);
            }
           
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());

        }

    }
}
