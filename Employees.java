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
  public String getId(){
    return id;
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
    if(name!=null && !name.trim().isEmpty())
      this.name=name;
  }
  public void setDepartment(String dept){
    if(dept!=null && !dept.trim().isEmpty())
      this.dept=dept;
  }
  public void setDesignation(String desig){
    if(desig!=null && !desig.trim().isEmpty())
      this.desig=desig;
  }
  public void setSalary(int salary){
    if(salary>=0)
      this.salary=salary;
  }
  public void setHRA(int hra){
    if(hra>=0)
      this.hra=hra;
  }
  public void setBonus(int bonus){
    if(bonus>=0)
      this.bonus=bonus;
  }
  public void setAllowance(int allowance){
    if(allowance>=0)
      this.allowance=allowance;
  }
  public void setPF(int pf){
    if(pf>=0)
      this.pf=pf;
  }
  public void setPT(int pt){
    if(pt>=0)
      this.pt=pt;;
  }
  
  @Override
    public String toString(){
        return "Employee name: "+name+"\nEmployee Department: "+dept+"\nEmployee Designation: "+desig+"\nEmployee salary: "+salary+"\nEmployee HRA: "+hra+"\nEmployee bonus: "+bonus+"\nEmployee allowance: "+allowance+"\nEmployee PF: "+pf+"\nEmployee PT: "+pt;
    }
}
