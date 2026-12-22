import java.sql.*;
import java.util.Scanner;

public class revisionBATCH {

    private static final String url="jdbc:mysql://localhost:3306/newst";
    private static final String username="root";
    private static final String password="Rohan2096";
    public static void main(String[] args) {
        try {
             Connection conn=DriverManager.getConnection(url,username,password);
             Scanner sc=new Scanner(System.in);
             String query="INSERT INTO newstudent(name,age,marks) VALUES(?,?,?)";
             PreparedStatement ps=conn.prepareStatement(query);

             while(true){
             System.out.print("Enter name : ");
             String name=sc.next();
             System.out.print("enter age : ");
             int age=sc.nextInt();
             System.out.print("Enter marks : ");
             double marks=sc.nextDouble();
             ps.setString(1,name);
             ps.setInt(2,age);
             ps.setDouble(3,marks);
             ps.addBatch();
             

             System.out.println("want to add more data (Y/N) : ");
             String choice=sc.next();
             if(choice.toUpperCase().equals("N")){
                 break;
             }
            }
             int [] arr=ps.executeBatch();

             

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
}
