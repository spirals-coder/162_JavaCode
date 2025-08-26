public class methodCode{
    int id;
    String name;

    methodCode(){  //constructor
        // id=111;
        // name ="Tanvay";
         System.out.println("Hello from default constructor");
    }

    methodCode(int id, String name){ // parameteralised constructor
          this.id=id;  //local variable
          this.name=name;  //to differentiate local variable and instance variable
    }

    public void displayMethod(){
        System.out.println("Hello from display method");
        System.out.println("Details are: " +  id+" " + name);
    }

    public static void main(String[] args) {
        methodCode n1= new methodCode();
         n1.id=101;
        n1.name="sakshi";
        n1.displayMethod();

         methodCode n2 = new methodCode();
         n2.id = 102;
         n2.name = "Akarsh";

         n2.displayMethod();

        methodCode n3 = new methodCode(111,"ParaName");
        n3.displayMethod();
        System.out.println("This is pararmeterized constructor");


    }
}
