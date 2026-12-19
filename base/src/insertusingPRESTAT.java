import java.sql.*;
public class insertusingPRESTAT {
    private static final String url="jdbc:mysql://localhost:3306/dbrev";
    private static final String username="root";
    private static final String password = "Rohan2096";
    public static void main(String[] args) {
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");

        }catch(Exception e)
        { 
            System.out.println(e.getMessage());
        }
        try{
            Connection conn=DriverManager.getConnection(url ,username,password);
            String query="INSERT INTO STUDENT(id ,name,age,marks) VALUES(?,?,?,?)";
            PreparedStatement ps=conn.prepareStatement(query);
            ps.setInt(1,3);
            ps.setString(2,"Mohan");
            ps.setInt(3,18);
            ps.setDouble(4,98.5);
            int n=ps.executeUpdate();
            if(n>0)
            {
                System.out.println("rows effected");
            }
        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    } 
     
    }

