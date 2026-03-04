package emp1;


import java.util.ArrayList;


 abstract class Employee{
	 private String name;
	 private int id;
	
	Employee(String name,int id){
		this.name=name;
		this.id=id;
	}
	
	public String getname()
	{
		return name;
	}
	
	public int getid() {
		return id;
	}
	
	public abstract double calculateSalary();
	
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ",salary="+ calculateSalary() +"]";
	}	
}

class FullTimeEmployee extends Employee{
	private int monthlySalary;
	
	public FullTimeEmployee(String name,int id,int monthlySalary) {
		super(name, id);
		this.monthlySalary=monthlySalary;	
	}
	
	@Override
	public double calculateSalary() {
		return monthlySalary;
	}
}
class PartTimeSalary extends Employee {
	private int workingHour;
	private int hourlyRate;
	
	public PartTimeSalary(String name,int id, int workingHour,int hourlyRate) {
		super(name, id);
		this.workingHour=workingHour;
		this.hourlyRate=hourlyRate;
	}

	@Override
	public double calculateSalary() {
		
		return workingHour*hourlyRate;
	}	
	
}
class PayRoll {
	private ArrayList< Employee> employeeList;
	
	
	public PayRoll() {
		employeeList = new ArrayList<>();
	}

	public void addEmployee(Employee employee)
	{
		employeeList.add(employee);
	}
	
	public void removeEmployee(int id) {
		Employee removeEmployee=null;
		for(Employee emp:employeeList)
		{
			if(emp.getid()==id)
			{
				removeEmployee=emp;
				break;
			}
		}
		if(removeEmployee !=null)
		{
			employeeList.remove(removeEmployee);
		}
	}
	
	public void display() {
		for(Employee emp:employeeList)
		{
			System.out.println(emp);
		}
	}
}
public class Main {

	public static void main(String[] args) {
		PayRoll payroll=new PayRoll();
		
		FullTimeEmployee emp1=new FullTimeEmployee("heera", 189, 70000);
		PartTimeSalary emp2=new PartTimeSalary("nishi", 198, 20,1000 );
		
		payroll.addEmployee(emp1);
		payroll.addEmployee(emp2);
		
		System.out.println("Initial Employee Details:");
		payroll.display();
		
		
		 System.out.println("\nRemoving Employee...");
		 payroll.removeEmployee(189);
		 
		 System.out.println("\nDisplay Employee...");
		 payroll.display();
	}

}
