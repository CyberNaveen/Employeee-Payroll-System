import java.util.*;
public class EmployeeDetails implements EmployeeSystem{
    private Map<String, Employees> map=new HashMap<>();
    private Scanner sc=new Scanner(System.in);
    private static final int OVERTIME_RATE=200;
    
    @Override
    public void addEmployee(){
        System.out.print("Enter Employee ID: ");
        String id=sc.nextLine();
        if(map.containsKey(id)){
            System.out.println("Employee detail with id already exist.");
            return;
        }
        System.out.print("Enter Employee Name: ");
        String employeeName=sc.nextLine();
        System.out.print("Enter Employee department: ");
        String employeeDept=sc.nextLine();
        System.out.print("Enter Employee Designation: ");
        String employeeDesig=sc.nextLine();
        int employeeSalary=getPositiveInt("Enter Employee Basic salary: ");
        int employeeHRA=getPositiveInt("Enter Employee HRA: ");
        int employeeBonus=getPositiveInt("Enter Employee Bonus amount: ");
        int employeeAllowance=getPositiveInt("Enter Employee Allowance: ");
        int employeePF=getPositiveInt("Enter Employee PF: ");
        int employeePT=getPositiveInt("Enter Employee Professional Tax: ");
        Employees e=new Employees(id, employeeName, employeeDept, employeeDesig, employeeSalary, employeeHRA, employeeBonus, employeeAllowance, employeePF, employeePT);
        map.put(id, e);
        System.out.println("Record inserted successfully..");
        System.out.println();
    }
    private int getPositiveInt(String prompt){
        int value;
        while(true){
            System.out.print(prompt);
            if(sc.hasNextInt()){
                value=sc.nextInt();
                if(value>=0){
                    sc.nextLine();
                    return value;
                } 
                else{
                    System.out.println("Value cannot be negative. Please try again.");
                }
            } 
            else{
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
            }
        }
    }
    
    @Override
    public void displayEmployees(){
        if(map.isEmpty()){
            System.out.println("Record is empty");
            return;
        }
        System.out.println();
        for(Map.Entry<String, Employees> entry : map.entrySet()) {
            System.out.println("Employee ID: " + entry.getKey());
            System.out.println(entry.getValue());
            System.out.println("---------------------------");
        }
        System.out.println();
    }
    
    @Override
    public void viewEmployee() {
        System.out.print("Enter employee id to search: ");
        String id = sc.nextLine();
        Employees E = map.get(id);
        
        if (E == null) {
            System.out.println("Employee not found");
            return;
        }
        
        System.out.println();
        System.out.println("Employee ID: " + id);
        System.out.println(E);
        System.out.println();
    }
    
    @Override
    public void updateEmployee() {
        System.out.print("Enter employee ID: ");
        String id = sc.nextLine();
        Employees E = map.get(id);
        
        if (E == null) {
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
        System.out.print("Enter Your choice (1-9): ");
        
        int choice = sc.nextInt();
        sc.nextLine();
        
        switch (choice) {
            case 1:
                System.out.print("Enter employee name to update: ");
                E.setName(sc.nextLine());
                break;
            case 2:
                System.out.print("Enter department name to update: ");
                E.setDepartment(sc.nextLine());
                break;
            case 3:
                System.out.print("Enter designation to update: ");
                E.setDesignation(sc.nextLine());
                break;
            case 4:
                System.out.print("Enter basic salary to update: ");
                E.setSalary(sc.nextInt());
                sc.nextLine();
                break;
            case 5:
                System.out.print("Enter HRA amount to update: ");
                E.setHRA(sc.nextInt());
                sc.nextLine();
                break;
            case 6:
                System.out.print("Enter Bonus amount to update: ");
                E.setBonus(sc.nextInt());
                sc.nextLine();
                break;
            case 7:
                System.out.print("Enter Allowance amount to update: ");
                E.setAllowance(sc.nextInt());
                sc.nextLine();
                break;
            case 8:
                System.out.print("Enter PF amount to update: ");
                E.setPF(sc.nextInt());
                sc.nextLine(); 
                break;
            case 9:
                System.out.print("Enter professional tax to update: ");
                E.setPT(sc.nextInt());
                sc.nextLine();
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }
        System.out.println("Record updated successfully");
    }
    
    @Override
    public void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        String id = sc.nextLine();
        
        if (map.remove(id) != null) {
            System.out.println("Record deleted successfully");
        } else {
            System.out.println("Record not found");
        }
    }
    
    @Override
    public void calculatePayroll() {
        System.out.print("Enter employee ID: ");
        String id = sc.nextLine();
        
        Employees E = map.get(id);
        if (E == null) {
            System.out.println("Employee not found!");
            return;
        }
        
        System.out.println();
        System.out.print("Enter working days (28/30/31): ");
        int wDays = sc.nextInt();
        sc.nextLine(); // consume newline
        
        if (wDays < 0) {
            System.out.println("Working days cannot be negative!");
            return;
        }
        
        System.out.println();
        System.out.print("Enter Employee's days present: ");
        int days = sc.nextInt();
        sc.nextLine(); // consume newline
        
        if (days < 0 || days > wDays) {
            System.out.println("Invalid days present!");
            return;
        }
        
        System.out.println();
        System.out.print("Enter overtime hours: ");
        int hours = sc.nextInt();
        sc.nextLine(); // consume newline
        
        if (hours < 0) {
            System.out.println("Overtime hours cannot be negative!");
            return;
        }
        
        System.out.println();
        
        int basicSalary = E.getSalary();
        int hra = E.getHRA();
        int bonus = E.getBonus();
        int allowance = E.getAllowance();
        int pf = E.getPF();
        int pt = E.getPT();
        int overtimePay = hours * OVERTIME_RATE;
        
        double dailySalary = (double) basicSalary / wDays;
        double grossSalary = (dailySalary * days) + hra + bonus + allowance + overtimePay;
        double totalDeductions = pf + pt;
        double netSalary = grossSalary - totalDeductions;
        
        System.out.println("Present salary      : " + basicSalary);
        System.out.println("HRA                 : " + hra);
        System.out.println("Bonus               : " + bonus);
        System.out.println("Allowance           : " + allowance);
        System.out.println("Overtime Pay        : " + overtimePay);
        System.out.println("-------------------------------");
        System.out.printf("Gross salary        : %.2f\n", grossSalary);
        System.out.println("-------------------------------");
        System.out.println("PF                  : " + pf);
        System.out.println("Professional Tax    : " + pt);
        System.out.println("-------------------------------");
        System.out.println("Total Deductions    : " + totalDeductions);
        System.out.println("-------------------------------");
        System.out.printf("Net salary          : %.2f\n", netSalary);
        System.out.println();
    }
}
