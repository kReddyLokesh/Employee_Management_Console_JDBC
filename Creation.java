package Libraries.Employee_Database.Employe;

import java.sql.*;

public class Creation {
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/Employee";
        String user="root";
        String password="root";
        try(Connection conn=DriverManager.getConnection(url, user, password)){
            System.out.println("Database connected Successfully");
            Statement stmt=conn.createStatement();
            int n=stmt.executeUpdate("create table emp"
                +"(emp_id int primary key,"
                +"emp_name varchar(20),"
                +"emp_job_role varchar(20),"
                +"hire_date date,"
                +"salary double);");
            System.out.println("Table created Successfully! "+n);         
            conn.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
