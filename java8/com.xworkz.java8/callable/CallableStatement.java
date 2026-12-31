package callable;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CallableStatement {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "Shivu@2003";

        try(Connection connection=DriverManager.getConnection(url,username,password); java.sql.CallableStatement callableStatement=connection.prepareCall("{call getEmployeeDetails(?)}")) {

            callableStatement.setInt(1, 1);
            ResultSet resultSet = callableStatement.executeQuery();

            while (resultSet.next()) {

                System.out.println("ID: " +resultSet.getInt("id"));
                System.out.println("Nam+e: " +resultSet.getString("emp_name"));
                System.out.println("Salary: " +resultSet.getDouble("salary"));
            }
            resultSet.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
