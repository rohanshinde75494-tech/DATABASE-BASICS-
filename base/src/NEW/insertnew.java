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
            String query =String.format("INSERT INTO newstudent(name,age,marks) VALUES('%s',%o,%f) ","rahul",24,80.4 );
            int ra =stat.executeUpdate(query);
            if(ra>0)
            {
                System.out.println("Rows inserted successfullly");
            }
            else{
                System.out.println("Rows are not inserted");
            }
        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
