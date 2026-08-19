package backend;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeService extends DBconnect {

    // Insert Employee
    public int insertEmployee(Employee employee) {
        int count = 0;
        try {
            String query = "insert into employees(name,salary,departmentcode) values(?,?,?)";

            PreparedStatement pst = super.con.prepareStatement(query);
            pst.setString(1, employee.getName());
            pst.setInt(2, employee.getSalary());
            pst.setString(3, employee.getDepartmentcode());

            count = pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Insert Error : " + e);
        }
        return count;
    }

    // Update Employee Details
    public int updateEmployee(Employee employee) {
        int count = 0;
        try {
            String query = "update employees set name=?, salary=?, departmentcode=? where id=?";

            PreparedStatement pst = super.con.prepareStatement(query);
            pst.setString(1, employee.getName());
            pst.setInt(2, employee.getSalary());
            pst.setString(3, employee.getDepartmentcode());
            pst.setInt(4, employee.getId());

            count = pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Update Error : " + e);
        }
        return count;
    }

    // Update Salary Only
    public int updateEmployeeSalary(int id, int salary) {
        int count = 0;
        try {
            String query = "update employees set salary=? where id=?";

            PreparedStatement pst = super.con.prepareStatement(query);
            pst.setInt(1, salary);
            pst.setInt(2, id);

            count = pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Update Salary Error : " + e);
        }
        return count;
    }

    // Delete Employee
    public int deleteEmployee(int id) {
        int count = 0;
        try {
            String query = "delete from employees where id=?";

            PreparedStatement pst = super.con.prepareStatement(query);
            pst.setInt(1, id);

            count = pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Delete Error : " + e);
        }
        return count;
    }

    // Select All Employees
    public ArrayList<Employee> selectAllEmployees() {

        ArrayList<Employee> employees = new ArrayList<>();

        try {
            String query = "select * from employees";

            PreparedStatement pst = super.con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                int eid = rs.getInt("id");
                String ename = rs.getString("name");
                String edepartmentcode = rs.getString("departmentcode");
                int esalary = rs.getInt("salary");

                Employee employee =
                        new Employee(eid, ename, edepartmentcode, esalary);

                employees.add(employee);
            }

        } catch (SQLException e) {
            System.out.println("Select Error : " + e);
        }

        return employees;
    }

    // Select Employee By ID
    public Employee selectEmployeeById(int id) {

        Employee employee = null;

        try {
            String query = "select * from employees where id=?";

            PreparedStatement pst = super.con.prepareStatement(query);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                int eid = rs.getInt("id");
                String ename = rs.getString("name");
                String edepartmentcode = rs.getString("departmentcode");
                int esalary = rs.getInt("salary");

                employee =
                        new Employee(eid, ename, edepartmentcode, esalary);
            }

        } catch (SQLException e) {
            System.out.println("Select Error : " + e);
        }

        return employee;
    }
}