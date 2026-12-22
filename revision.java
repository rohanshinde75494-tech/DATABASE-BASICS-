import java.sql.*;
public class revision {
    private static final String url="jdbc:mysql://localhost:3306/newst";
    private static final String username="root";
    private static final String password="Rohan2096";
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        try{
            Connection conn=DriverManager.getConnection(url,username,password);   
            String query="SELECT * FROM newstudent ";
            PreparedStatement ps=conn.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                String name=rs.getString("name");
                System.out.println(name);
                int age =rs.getInt("age");
                System.out.println(age);
                double marks=rs.getDouble("marks");
                System.out.println(marks);


            }


        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }


    }
}
