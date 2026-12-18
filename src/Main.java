import java.sql.*;
import java.util.Scanner;

public class Main
{
    private static final String url ="jdbc:mysql://localhost:3306/mydb";
    private static final String username="root";
    private static final String password="EXE707";
    public static void main(String[] args)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver"); //drivers loaded
        }
        catch (ClassNotFoundException e)
        {
            System.out.println(e.getMessage());
        }
        try
        {
          Connection connection=DriverManager.getConnection(url,username,password);
          Statement statement=connection.createStatement();
          Scanner sc=new Scanner(System.in);
          while(true)
          {
              System.out.println("Enter!");
              int id = sc.nextInt();
              String name = sc.next();
              int salary = sc.nextInt();
              System.out.println("Y/N");
              String choice=sc.next();
              String query=String.format("INSERT INTO employees(id ,name,salary) VALUES(%d,'%s',%d)", id,name,salary);
              statement.addBatch(query);
              if(choice.equals("N"));
              {
                  break;
              }
          }
          int[] arr=statement.executeBatch();
          /*while (resultSet.next())
          {
              int id=resultSet.getInt("id");
              String name =resultSet.getString("name");
              int salary=resultSet.getInt("salary");
              System.out.println("ID: "+id);
              System.out.println("Name: "+name);
              System.out.println("Salary: "+salary);
              System.out.println();
          }*/
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }

    }
}
