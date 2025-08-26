public class EmployeeStatic {
    int Emp_id;          
    static String org;  
   
    static {
        org = "Kiet";
    }

    public static void main(String[] args) {
        EmployeeStatic.org = "Kiet";

        EmployeeStatic es = new EmployeeStatic();
        es.Emp_id = 102;

        System.out.println("Employee ID: " + es.Emp_id);
        System.out.println("Organization: " + EmployeeStatic.org);
    }
}
