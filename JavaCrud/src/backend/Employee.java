package backend;
public class Employee
{
    private int id;
    private String name;
    private String departmentcode;
    private int salary;

    public Employee(int id, String name, String departmentcode, int salary) {
        this.id = id;
        this.name = name;
        this.departmentcode = departmentcode;
        this.salary = salary;
    }

    public Employee(String name, String departmentcode, int salary) {
        this.name = name;
        this.departmentcode = departmentcode;
        this.salary = salary;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartmentcode() {
        return departmentcode;
    }

    public void setDepartmentcode(String departmentcode) {
        this.departmentcode = departmentcode;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
