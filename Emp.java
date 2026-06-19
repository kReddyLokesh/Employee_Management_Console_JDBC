package Libraries.Employee_Database.Employe;
import java.sql.*;
import java.util.Scanner;

public class Emp {
    static String url="jdbc:mysql://localhost:3306/Employee";
    static String user="root";
    static String password="root";
    public void addEmployee(){
        try(Connection conn=DriverManager.getConnection(url, user, password)){
            Scanner scnr=new Scanner(System.in);
            System.out.print("Enter Emp_Id: ");
            int id=scnr.nextInt();
            scnr.nextLine();
            System.out.print("Enter Emp_Name: ");
            String name=scnr.nextLine();
            System.out.print("Enter Emp_Role: ");
            String role=scnr.nextLine();
            System.out.print("Enter Hire_Date(yyyy-mm-dd): ");
            String hire_date=scnr.nextLine();
            scnr.nextLine();
            System.out.print("Enter Salary: ");
            Double salary=scnr.nextDouble();
            scnr.nextLine();
            String s1="insert into emp values("+id+",'"+name+"','"+role+"','"+hire_date+"',"+salary+");";
            PreparedStatement s=conn.prepareStatement(s1);
            int n=s.executeUpdate(s1);
            System.out.println("Row inserted Successfully "+n);
            scnr.close();
            conn.close();
        }catch(SQLException e){
            e.printStackTrace(); 
        }

    }
    public void displayEmployee(){
        try(Connection conn=DriverManager.getConnection(url, user, password)){
            System.out.println("Database connected Successfully");
            Statement stmt=conn.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE, 
                ResultSet.CONCUR_READ_ONLY);
            ResultSet rs=stmt.executeQuery("select * from emp;");
            System.out.println("Id   "+"Name      "+"Role     "+"Hire_Date "+"Salary   ");
            System.out.println("--------------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("emp_id")+"  "+rs.getString("emp_name")+"  "+rs.getString("emp_job_role")+"  "+rs.getDate("hire_date")+"  "+rs.getDouble("salary"));
            }
            conn.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void updateSalary(){
        Scanner scnr=new Scanner(System.in);
        System.out.print("Enter emp_id");
        int id=scnr.nextInt();
        System.out.print("Enter salary:");
        Double updated=scnr.nextDouble();
        try(Connection conn=DriverManager.getConnection(url, user, password)){
            Statement s=conn.createStatement();
            String s1="update emp set salary="+updated+"where emp_id="+id+";";
            int n=s.executeUpdate(s1);
            System.out.println("Updated salary "+n);
            scnr.close();
            conn.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void deleteEmployee(){
        Scanner scnr=new Scanner(System.in);
        System.out.println("Enter emp_id");
        int id=scnr.nextInt();
        try(Connection conn=DriverManager.getConnection(url, user, password)){
            Statement s=conn.createStatement();
            String s1="delete from emp where emp_id="+id+";";
            int n=s.executeUpdate(s1);
            System.out.println("Deleted Emp with id "+id+" "+n);
            scnr.close();
            conn.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void displayColumnDetails(){
        Scanner scnr=new Scanner(System.in);
        System.out.print("Enter Column Name:");
        String col=scnr.nextLine();
        try(Connection conn=DriverManager.getConnection(url, user, password)){
            Statement s=conn.createStatement();
            String s1="select "+col+" from emp;";
            ResultSet rs=s.executeQuery(s1);
            System.out.println(" "+col+" ");
            System.out.println("------------");
            while(rs.next()){
                System.out.println(rs.getObject(""+col+""));
            }
            scnr.close();
            conn.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
      Scanner scnr=new Scanner(System.in);
      System.out.println("1.Add Student");
      System.out.println("2.Display Emp Details");
      System.out.println("3.Update Salary");
      System.out.println("4.Delete Employee");
      System.out.println("5.Display Column Details");
      System.out.println("6.Exit");
      System.out.print("Enter choice: ");
      int ch=scnr.nextInt();
      while(ch!=6){
        Emp e=new Emp();
        switch(ch){
            case 1:e.addEmployee();break;
            case 2:e.displayEmployee();break;
            case 3:e.updateSalary();break;
            case 4:e.deleteEmployee();break;
            case 5:e.displayColumnDetails();break;
        }
        System.out.println("1.Add Student");
        System.out.println("2.Display Emp Details");
        System.out.println("3.Update Salary");
        System.out.println("4.Delete Employee");
        System.out.println("5.Display Column Details");
        System.out.println("6.Exit");
        System.out.print("Enter choice: ");
        ch=scnr.nextInt();
      }
      scnr.close();
    }
}
