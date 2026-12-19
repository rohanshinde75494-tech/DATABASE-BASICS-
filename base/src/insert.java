import java.sql.*;
public class insert {
    private static final String url="jdbc:mysql://localhost:3306/dbrev";
    private static final String username= "root";
    private static final String password ="Rohan2096";
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        try {
            Connection conn=DriverManager.getConnection(url,username,password);
            Statement stat=conn.createStatement();
            String query=String.format("INSERT INTO student(id,name,age,marks) VALUES(%d,'%s',%d,%f)",2,"Rahul",23,97.2);
            int n=stat.executeUpdate(query);
            if(n>0){
                System.out.println("Rows effected");
            }

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

    }
    
}
