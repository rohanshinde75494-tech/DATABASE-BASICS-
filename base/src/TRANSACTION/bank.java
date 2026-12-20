package TRANSACTION;
import java.util.Scanner;
import java.sql.*;
public class bank {
    private static final String url="jdbc:mysql://localhost:3306/bankmgnt";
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
                conn.setAutoCommit(false);
                System.out.print("Enter money to credit : ");
                int amount=sc.nextInt();
                System.out.print("Enter accno to credit : ");
                int can=sc.nextInt();
                System.out.print("Enter acc no to debit : ");
                int dan=sc.nextInt();
                String dq="UPDATE lenden SET balance=balance-? WHERE accno=?";
                String cq="UPDATE lenden SET balance=balance +? WHERE accno=?";
                PreparedStatement dps=conn.prepareStatement(dq);
                PreparedStatement cps=conn.prepareStatement(cq);
                dps.setInt(1,amount);
                dps.setInt(2,dan);
                cps.setInt(1,amount);
                cps.setInt(2,can);
               int ra1= dps.executeUpdate();
               int ra2= cps.executeUpdate();
               if(ischeck(conn,amount,dan))
               {
                conn.commit();
                 System.out.println("Transaction done successfully !");
               }
               else{
                conn.rollback();
                System.out.println("Transaction is incomplete and rollbacked !");
               }





        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

     static boolean ischeck(Connection conn, int amount, int accno){
                try{
                         String query="SELECT * FROM lenden WHERE accno=?";
                         PreparedStatement ps=conn.prepareStatement(query);
                         ps.setInt(1,accno);
                         ResultSet rs=ps.executeQuery();
                         if(rs.next())
                         {
                            int cb=rs.getInt("balance");
                            if(amount>cb)
                            {
                                return false;
                            }
                            else{
                                return true;
                            }
                         }
                         
                }catch(Exception e)
                {
                    System.out.println(e.getMessage());
                }
                return false;
     }
}
