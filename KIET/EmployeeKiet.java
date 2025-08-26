package KIET;

public class EmployeeKiet {

    public String Emp_Name;     
    private int Salary;        
    protected int Emp_id;      
    String Organization;       
    
    public void setSalary(int Salary) {
        this.Salary = Salary;
    }

    public int getSalary() {
        return this.Salary;
    }

    void employeeDetails() {
        System.out.println("Details of KIET employees are: ");
        System.out.println("Employee ID: " + Emp_id);
        System.out.println("Employee Name: " + Emp_Name);
        System.out.println("Salary: " + Salary);
        System.out.println("Organization: " + Organization);
    }

    public static void main(String[] args) {
        EmployeeKiet ek = new EmployeeKiet();
        ek.Emp_Name = "Akki";
        ek.Emp_id = 12;
        ek.setSalary(300000);        
        ek.Organization = "KIET GROUPS";

        ek.employeeDetails();      
    }
}
