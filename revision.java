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
        //--------------------------->>RETRIEVE DATA<<---------------------------------------------------
        // try{
        //     Connection conn=DriverManager.getConnection(url,username,password);   
        //     String query="SELECT * FROM newstudent ";
        //     PreparedStatement ps=conn.prepareStatement(query);
        //     ResultSet rs=ps.executeQuery();
        //     while(rs.next())
        //     {
        //         String name=rs.getString("name");
        //         System.out.println(name);
        //         int age =rs.getInt("age");
        //         System.out.println(age);
        //         double marks=rs.getDouble("marks");
        //         System.out.println(marks);


        //     }
        try{

            Connection conn=DriverManager.getConnection(url ,username,password);
            String query="INSERT INTO newstudent(name,age,marks) VALUES(?,?,?)";
            PreparedStatement ps=conn.prepareStatement(query);
          
            
                ps.setString(1,"kamal");
                ps.setInt(2,30);
                ps.setDouble(3,80.3);
                  int ra=ps.executeUpdate();
            if(ra>0){
                System.out.println("data entered successfully !");

            }else{
                System.out.println("date not enterde !");
            }

        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }


    }
}
