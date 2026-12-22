package NEW;
import java.sql.*;
import java.util.Scanner;
public class insertUSINGbatchprocessing {
    private static final String url="jdbc:mysql://localhost:3306/newst";
    private static final String username="root";
    private static final String password="Rohan2096";
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        try{
            Scanner sc=new Scanner(System.in);
                Connection conn=DriverManager.getConnection(url,username,password);
                String query="INSERT INTO newstudent(name,age,marks) VALUES(? ,? ,? )";
                PreparedStatement ps= conn.prepareStatement(query);
                while(true)
                {
                     System.out.print("name= ");
                     String name=sc.next();
                     System.out.print("age= ");
                     int age=sc.nextInt();
                     System.out.print("marks= ");
                     double marks=sc.nextDouble();
                     System.out.println("Enter more data (Y/N) : ");
                     String choice=sc.next();
                     ps.setString(1,name);
                     ps.setInt(2,age);
                     ps.setDouble(3,marks);
                     ps.addBatch();

                     if(choice.toUpperCase().equals("N"))
                     {
                        break;
                     }
                }
                int arr[]=ps.executeBatch();



        }catch(Exception e)
        {
                 System.out.println(e.getMessage());
        }
    }
    
}
