public class Employees{
  String id,name,dept,desig;
  int salary,hra,bonus,allowance,pf,pt;
  public Employees(String id,String name,String dept,String desig,int salary,int hra,int bonus,int allowance,int pf,int pt){
    this.id=id;
    this.name=name;
    this.dept=dept;
    this.desig=desig;
    this.salary=salary;
    this.hra=hra;
    this.bonus=bonus;
    this.allowance=allowance;
    this.pf=pf;
    this.pt=pt;
  }
  public String getName(){
    return name;
  }
  public String getDepartment(){
    return dept;
  }
  public String getDesignation(){
    return desig;
  }
  public int getSalary(){
    return salary;
  }
  public int getHRA(){
    return hra;
  }
  public int getBonus(){
    return bonus;
  }
  public int getAllowance(){
    return allowance;
  }
  public int getPF(){
    return pf;
  }
  public int getPT(){
    return pt;
  }
  public void setName(String name){
    this.name=name;
  }
  public void setDepartment(String dept){
    this.dept=dept;
  }
  public void setDesignation(String desig){
    this.desig=desig;
  }
  public void setSalary(int salary){
    this.salary=salary;
  }
  public void setHRA(int hra){
    this.hra=hra;
  }
  public void setBonus(int bonus){
    this.bonus=bonus;
  }
  public void getAllowance(int allowance){
    this.allowance=allowance;
  }
  public void setPF(int pf){
    this.pf=pf;
  }
  public void setPT(int pt){
    this.pt=pt;;
  }
  
  @Override
    public String toString(){
        return "Employee name: "+name+"\nEmployee Department: "+dept+"\nEmployee Designation: "+desig+"\nEmployee salary: "+salary+"\nEmployee HRA: "+hra+"\nEmployee bonus: "+bonus+"\nEmployee allowance: "+allowance+"\nEmployee PF: "+pf+"\nEmployee PT: "+pt;
    }
}
