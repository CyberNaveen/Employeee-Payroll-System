import java.util.*;
public class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    EmployeeSystem ES=new EmployeeDetails();
    while(true){
      System.out.println("1. Add new Employee details");
      System.out.println("2. View Employee");
      System.out.println("3. Update Employee");
      System.out.println("4. Delete Employee");
      System.out.println("5. Calculate Payroll");
      System.out.println("6. List All Employees");
      System.out.println("7. Exit");
      int choice=sc.nextInt();
      switch(choice){
        case 1:
          ES.addEmployee();
          break;
        case 2:
          ES.viewEmployee();
          break;
        case 3:
          ES.updateEmployee();
          break;
        case 4:
          ES.deleteEmployee();
          break;
        case 5:
          ES.calculatePayroll();
          break;
        case 6:
          ES.displayEmployees();
          break;
        case 7:
          System.out.println("System exiting....");
          System.exit(0);
        default:
          System.out.println("Inavlid choice");
      }
    }
  }
}
