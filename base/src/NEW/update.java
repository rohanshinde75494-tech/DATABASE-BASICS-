package NEW;

import java.sql.*;

public class update {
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
            String query =String.format("UPDATE newstudent SET name='%s',age=%o WHERE id=%o","mohan",27,3);
            int ra=stat.executeUpdate(query);
            if(ra>0)
            {
                System.out.println("Table updated");
            }
            else{
                System.out.println("Table not updated");
            }

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
