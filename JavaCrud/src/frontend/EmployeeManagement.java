package frontend;
import backend.Employee;
import backend.EmployeeService;

import java.util.ArrayList;
import java.util.Scanner;
public class EmployeeManagement
{
    public static  void menudisplay()
    {
        System.out.println("1. Add New");
        System.out.println("2. View all");
        System.out.println("3. Search By ID");
        System.out.println("4. Delete");
        System.out.println("5. Modify");
        System.out.println("0. Exit");
    }
    public static void main(String[] args) {
        EmployeeService servobject = new EmployeeService();
        Scanner scanner = new Scanner(System.in);
        while(true)
        {
            menudisplay();
            System.out.println("Enter choice:");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if(choice==0)
            {
                servobject.dbclose();
                System.out.println("Thank you!!");
                break;
            }
            switch (choice)
            {
                case 1:
                    System.out.print("Name : ");
                    String name = scanner.nextLine();

                    System.out.print("Department Code : ");
                    String dept = scanner.nextLine();

                    System.out.print("Salary : ");
                    int salary = scanner.nextInt();
                    scanner.nextLine();

                    Employee iemployee = new Employee(name,dept,salary);
                    int count = servobject.insertEmployee(iemployee);
                    System.out.println(count==0 ? "Not Saved" : "Saved");
                    break;
                case 2:
                    ArrayList<Employee> employees = servobject.selectAllEmployees();
                    employees.forEach((employee)->{
                        System.out.print(employee.getId()+"\t");
                        System.out.print(employee.getName()+"\t");
                        System.out.print(employee.getDepartmentcode()+"\t");
                        System.out.println(employee.getSalary());
                    });
                    break;
                case 3:
                    System.out.print("Enter Employee ID : ");
                    int sid = scanner.nextInt();
                    scanner.nextLine();

                    Employee semp = servobject.selectEmployeeById(sid);

                    if(semp == null)
                    {
                        System.out.println("Employee Not Found");
                    }
                    else
                    {
                        System.out.println("ID : " + semp.getId());
                        System.out.println("Name : " + semp.getName());
                        System.out.println("Department : " + semp.getDepartmentcode());
                        System.out.println("Salary : " + semp.getSalary());
                    }
                    break;
                case 4:
                    System.out.print("Enter Employee ID : ");
                    int did = scanner.nextInt();
                    scanner.nextLine();

                    Employee demp = servobject.selectEmployeeById(did);

                    if(demp == null)
                    {
                        System.out.println("Employee Not Found");
                    }
                    else
                    {
                        System.out.println("ID : " + demp.getId());
                        System.out.println("Name : " + demp.getName());
                        System.out.println("Department : " + demp.getDepartmentcode());
                        System.out.println("Salary : " + demp.getSalary());

                        System.out.print("Are you sure to delete (Y/N) ? ");
                        String confirm = scanner.nextLine();

                        if(confirm.equalsIgnoreCase("Y"))
                        {
                            int result = servobject.deleteEmployee(did);

                            if(result > 0)
                                System.out.println("Employee Deleted Successfully");
                            else
                                System.out.println("Delete Failed");
                        }
                    }
                    break;
                    //get id
                    //call selectbyid()
                    //if null, invalid ID message
                    //display employee data if not null.
                    //are you sure to delte??
                    //then call sevobj.deletefun()
                case 5:
                    System.out.print("Enter Employee ID : ");
                    int uid = scanner.nextInt();
                    scanner.nextLine();

                    Employee uemp = servobject.selectEmployeeById(uid);

                    if(uemp == null)
                    {
                        System.out.println("Employee Not Found");
                    }
                    else
                    {
                        System.out.println("Current Details");
                        System.out.println("ID : " + uemp.getId());
                        System.out.println("Name : " + uemp.getName());
                        System.out.println("Department : " + uemp.getDepartmentcode());
                        System.out.println("Salary : " + uemp.getSalary());

                        System.out.print("New Name : ");
                        String newName = scanner.nextLine();

                        System.out.print("New Department : ");
                        String newDept = scanner.nextLine();

                        System.out.print("New Salary : ");
                        int newSalary = scanner.nextInt();
                        scanner.nextLine();

                        Employee updateEmp =
                                new Employee(uid, newName, newDept, newSalary);

                        int result = servobject.updateEmployee(updateEmp);

                        if(result > 0)
                            System.out.println("Employee Updated Successfully");
                        else
                            System.out.println("Update Failed");
                    }
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("-------------------\n\n");
        }
        scanner.close();
    }
}
