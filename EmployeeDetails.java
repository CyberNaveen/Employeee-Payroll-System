import java.util.*;
public class EmployeeDetails implements EmployeeSystem{
  private Map<String,Employees> map=new HashMap<>();
  private Scanner sc=new Scanner(System.in);
  @Override
  public void addEmployee(){
    System.out.print("Enter Employee ID :");
    String id=sc.nextLine();
    if(map.containsKey(id)){
      System.out.println("Employee detail with id already exist.");
      return;
    }
    System.out.print("Enter Employee Name :");
    String employeeName=sc.nextLine();
    System.out.print("Enter Employee department :");
    String employeeDept=sc.nextLine();
    System.out.print("Enter Employee Designation :");
    String employeeDesig=sc.nextLine();
    System.out.print("Enter Employee Basic salary :");
    int employeeSalary=sc.nextInt();
    System.out.print("Enter Employee HRA :");
    int employeeHRA=sc.nextInt();
    System.out.print("Enter Employee Bonus amount :");
    int employeeBonus=sc.nextInt();
    System.out.print("Enter Employee Allowance :");
    int employeeAllowance=sc.nextInt();
    System.out.print("Enter Employee PF :");
    int employeePF=sc.nextInt();
    System.out.print("Enter Employee Professional Tax :");
    int employeePT=sc.nextInt();
    sc.nextLine();
    Employees e=new Employees(id,employeeName,employeeDept,employeeDesig,employeeSalary,employeeHRA,employeeBonus,employeeAllowance,employeePF,employeePT);
    map.put(id,e);
    System.out.println("Record inserted successfully..");
    System.out.println();
  }
  
  @Override
  public void displayEmployees(){
    if(map.isEmpty()){
      System.out.println("Record is empty");
      return;
    }
    System.out.println();
    for(Map.Entry<String,Employees>entry:map.entrySet()){
      System.out.println("Employee ID: " + entry.getKey());
      System.out.println(entry.getValue());
    }
    System.out.println();
  }
  
  @Override
  public void viewEmployee(){
    System.out.print("Enter employee id to search: ");
    String id=sc.nextLine();
    Employees E=map.get(id);
    if(E==null){
      System.out.println("Employee not found");
      return;
    }
    System.out.println();
    System.out.println("Employee ID: "+id);
    System.out.println(E);
    System.out.println();
  }
  
  @Override
  public void updateEmployee(){
    System.out.print("Enter employee ID: ");
    String id=sc.nextLine();
    Employees E=map.get(id);
    if(E==null){
      System.out.println("Employee Not found");
      return;
    }
    System.out.println("1. Employee name update");
    System.out.println("2. Employee department update");
    System.out.println("3. Employee designation update");
    System.out.println("4. Employee basic salary update");
    System.out.println("5. Employee HRA update");
    System.out.println("6. Employee Bonus update");
    System.out.println("7. Employee Allowance update");
    System.out.println("8. Employee PF update");
    System.out.println("9. Employee Professional Tax update");
    System.out.println("Enter Your choice(1-9)");
    int choice=sc.nextInt();
    sc.nextLine();
    switch(choice){
      case 1:
        System.out.print("Enter employee name to update");
        E.name=sc.nextLine();
        break;
      case 2:
        System.out.print("Enter department name to update");
        E.dept=sc.nextLine();
        break;
      case 3:
        System.out.println("Enter designation to update");
        E.desig=sc.nextLine();
        break;
      case 4:
        System.out.println("Enter basic salary to update");
        E.salary=sc.nextInt();
        sc.nextLine();
        break;
      case 5:
        System.out.println("Enter HRA amount to update");
        E.hra=sc.nextInt();
        sc.nextLine();
        break;
      case 6:
        System.out.println("Enter Bonus amount to update");
        E.bonus=sc.nextInt();
        sc.nextLine();
        break;
      case 7:
        System.out.println("Enter Allowance amount to update");
        E.allowance=sc.nextInt();
        sc.nextLine();
        break;
      case 8:
        System.out.println("Enter PF amount to update");
        E.pf=sc.nextInt();
        sc.nextLine();
        break;
      case 9:
        System.out.println("Enter professional tax to update");
        E.pt=sc.nextInt();
        sc.nextLine();
        break;
      default:
        System.out.println("Invalid choice");
    }
    System.out.println("Record updated successfully");
  }
  
  @Override
  public void deleteEmployee(){
    System.out.print("Enter Employee ID to delete :");
    String id=sc.nextLine();
    if(map.remove(id)!=null)
      System.out.println("Record deleted successfully");
    else
      System.out.println("Record not found");
  }
  
  @Override
  public void calculatePayroll(){
    System.out.print("Enter employee ID: ");
    String id=sc.nextLine();
    System.out.println();
    System.out.print("Enter working days(28/30/31): ");
    int wDays=sc.nextInt();
    System.out.println();
    System.out.print("Enter Employee's days present: ");
    int days=sc.nextInt();
    System.out.println();
    System.out.print("Enter overtime hours :");
    int hours=sc.nextInt();
    System.out.println();
    Employees E=map.get(id);
    int basicSalary=E.getSalary();
    int hra=E.getHRA();
    int bonus=E.getBonus();
    int allowance=E.getAllowance();
    int pf=E.getPF();
    int pt=E.getPT();
    
    double presentSalary=basicSalary/wDays;
    double total=((presentSalary*wDays)+hra+bonus+allowance+(hours*200))-(pf+pt);
    
    System.out.println("Present salary : "+basicSalary);
    System.out.println("HRA             : "+hra);
    System.out.println("Bonus           : "+bonus);
    System.out.println("Allowance       : "+allowance);
    System.out.println("Overtime Pay    : "+(hours*200));
    System.out.println("-------------------------------");
    System.out.println("Gross salary    : "+((presentSalary*wDays)+hra+bonus+allowance+(hours*200)));
    System.out.println("-------------------------------");
    System.out.println("PF              : "+pf);
    System.out.println("Professional Tax: "+pt);
    System.out.println("-------------------------------");
    System.out.println("Total Deductions: "+(pf+pt));
    System.out.println("-------------------------------");
    System.out.println("Net salary      : "+total);
    System.out.println();
  }
  
}
