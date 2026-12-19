
import java.sql.*;
import java.util.Scanner;
public class insertMULTIPLEdata {
    private static final String url ="jdbc:mysql://localhost:3306/dbrev";
 private static final String username ="root";
 private static final String password = "Rohan2096";
 public static void main(String[] args) {
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");

    }catch(Exception e){
          System.out.println(e.getMessage());
    }
    try{
        Connection conn=DriverManager.getConnection(url,username,password);
        String query="INSERT INTO STUDENT(id,name,age,marks) VALUES(?,?,?,?)";
        PreparedStatement ps=conn.prepareStatement(query);
        Scanner sc=new Scanner(System.in);
        while(true){
           System.out.print("Enter id : ");
           int id=sc.nextInt();
           System.out.print("Enter name : ");
           String name=sc.next();
           System.out.print("Enter age : ");
           int age=sc.nextInt();
           System.out.print("Enter marks : ");
           Double marks =sc.nextDouble();
           System.out.print("Add more Data (Y/N) : ");
           String choice=sc.next();
           
           ps.setInt(1,id);
           ps.setString(2,name);
           ps.setInt(3,age);
           ps.setDouble(4,marks);
           ps.addBatch();
           if(choice.toUpperCase().equals("N"))
           {
               break;
           }

        }
        ps.executeBatch();
    }
    catch(Exception e)
    {
        System.out.println(e.getMessage());
    }
 }
}
