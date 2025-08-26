public class Static {
    int Emp_id;            
    static String org;     

    static {
        org = "Kiet";
    }

    void details() {
        System.out.println("Employee ID: " + Emp_id);
        System.out.println("Organization: " + org);
    }

    public static void main(String[] args) {
        Static.org = "Kiet";

        Static es = new Static();
        es.Emp_id = 101;

        es.details();
    }
}
