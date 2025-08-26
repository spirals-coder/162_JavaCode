class Employee {
  int id;
  String name;
  String org;

  void details(){
    System.out.println("Details are: "+id+" "+name+" "+org);
  }
}
class Faculty extends Employee{
String dept;
String subject;
 void facultyDetails(){
  System.out.println("Details is:"+dept+"\nsubject is :"+subject);
 }
}

public class InheritanceSingle{
public static void main(String[] args) {
  Faculty f1 = new Faculty();
  
        f1.id = 101;
        f1.name = "Sakshi";
        f1.org = "Kiet";

        f1.dept = "Computer Science";
        f1.subject = "Java Programming";

        f1.details();        
        f1.facultyDetails(); 
}
}
