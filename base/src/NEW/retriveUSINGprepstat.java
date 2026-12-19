package NEW;
import java.sql.*;

public class retriveUSINGprepstat {
    
    private static final String url ="jdbc:mysql://localhost:3306/newst";
    private static final String username="root";
    private static final String password ="Rohan2096";
    public static void main(String[] args) {
        try{
                Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        // ------------------------RETRIEVE USING PREPARED STATEMENT--------------------------
        // try{
        //     Connection conn=DriverManager.getConnection(url,username,password);
        //     String query ="SELECT * FROM newstudent WHERE id=?";
        //     PreparedStatement ps=conn.prepareStatement(query);
        //     ps.setInt(1,1);
        //     ResultSet rs=ps.executeQuery();
        //     if(rs.next()){
        //          String name=rs.getString("name");
        //          System.out.println(name);
        //          int age=rs.getInt("age");
        //          System.out.println(age);
        //          double marks =rs.getDouble("marks");
        //          System.out.println(marks);

        //     }
        // }
        // catch(Exception e)
        // {
        //     System.out.println(e.getMessage());
        // }
        // --------------------------UPDATE USING PREPARED STATEMENT----------------------------------
        // try{
        //    Connection conn=DriverManager.getConnection(url,username,password);
        //    String query="UPDATE newstudent SET marks=? WHERE id=?";
        //    PreparedStatement ps=conn.prepareStatement(query);
        //    ps.setDouble(1,90.2);
        //    ps.setDouble(2,4);
        //    int ra=ps.executeUpdate();
        //    if(ra>0)
        //    {
        //     System.out.println("Data Updated !");
        //    }
        //    else{
        //     System.out.println("Data not Updated!");
        //    }


        // }catch(Exception e)
        // {
        //     System.out.println(e.getMessage());
        // }
        // -------------------------------DELETE ROW USING PREPARED STATEMENT-------------
        try{
             Connection conn=DriverManager.getConnection(url,username,password);
             String query="DELETE FROM newstudent WHERE id=?";
             PreparedStatement ps=conn.prepareStatement(query);
             ps.setInt(1,4);
             int ra=ps.executeUpdate();
             if(ra>0)
             {
                System.out.println("Row deleted");

             }
             else{
                System.out.println("Row not deleted!");
             }





        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
     }
}
