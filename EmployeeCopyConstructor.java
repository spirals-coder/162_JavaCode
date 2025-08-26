public class EmployeeCopyConstructor {
  int Emp_id;
  String Emp_name;  

EmployeeCopyConstructor(int i, String name){
  Emp_id=i;
  Emp_name=name;
}

EmployeeCopyConstructor(EmployeeCopyConstructor s2){
  Emp_id= s2.Emp_id;
  Emp_name=s2.Emp_name;
}

void printInfo(){
  System.out.println("Details of Employee are: "+Emp_id+ " "+Emp_name);
}

public static void main(String[] args) {
  EmployeeCopyConstructor ecc= new EmployeeCopyConstructor(101, "Akki");
  ecc.printInfo();

  EmployeeCopyConstructor copy = new EmployeeCopyConstructor(ecc);
  copy.printInfo();

  copy.Emp_id=200;
  System.out.println("Details after changing the values: ");
  copy.printInfo();
  ecc.printInfo();

//  EmployeeCopyConstructor copy;
//  copy=ecc;
//  copy.printInfo();

//  copy.Emp_id=23;
//  copy.Emp_name="Uttu";
//  System.out.println("details after change by copy: ");
//  copy.printInfo();
//  ecc.printInfo();
}



















}

