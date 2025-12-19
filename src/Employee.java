public class Employee {
    String name;
    int employeeID ;
    double salary;

     public Employee( String name,int id,double salary){
         this.name=name;
         this.salary = salary;
         this.employeeID = id;

     }
    void displayDetails(){
        System.out.println("name:"+name);
        System.out.println("employee id:"+ employeeID);
        System.out.println("salary"+salary);

    }
}
