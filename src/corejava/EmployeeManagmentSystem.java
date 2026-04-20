package corejava;

import java.util.*;

/*
 * Abstraction and Encapsulation
 * */
abstract class Person{
	//Encapsulated Fields
	private String name;
	private int age;
	
	// Constructor
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	// Getters for Name
	public String getName() {
		return name;
	}
	//Setter for Name
	public void setName(String name) {
		this.name = name;
	}
	
	//Getter for AGE(){
	public int getAge() {
		return age;
	}
	
	//Setter for AGE
	public void setAge(int age) {
		if(age > 0 && age <120) {
			this.age=age;
		}
	}
	
	public abstract void displayRole();
	
	//Concreate method
	public void displayBasicInfo() {
		System.out.println("Name: "+name);
		System.out.println("Age : "+age);
	}
}

/*
 * Inheritance 
 */
class Employee extends Person{
	private String employeeId;
	private double salary;
	protected String department;
	
	public Employee(String name, int age, String employeeId, double salary, String department) {
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
		this.department=department;
	}
	
	public String getEmployeeId() {
		return employeeId;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public String getDepartment() {
		return department;
	}
	
	 public void setSalary(double salary ) {
		 if(salary > 0) {
			 this.salary = salary;
		 }
	 }
	 
	 //PolyMorphism
	 @Override
	 public void displayRole() {
		 System.out.println("Role : Employee");
	 }
	
	 public double calculateBonus() {
		 return salary * 0.10;
	 }
	 
	 public void displayFullInfo() {
		 displayBasicInfo();
		 displayRole();
		 System.out.println("ID: "+employeeId);
		 System.out.println("Department: "+department);
		 System.out.println("Salary: "+salary);
		 System.out.println("Bonus ₹: "+calculateBonus());
		 System.out.println("------");
		 
	 }
}

/*
 * Second Level Inheritance
 */
class Manager extends Employee{
	private int teamSize;
	
	public Manager(String name,int age,String employeeId, double salary, String department, int teamSize) {
		super(name,age,employeeId,salary,department);
		this.teamSize = teamSize;
	}
	
	public int getTeamSize() {
		return teamSize;
	}
	
	@Override
	public void displayRole() {
		System.out.println("Role: Manager");
	}
	
	@Override
	public double calculateBonus() {
		return getSalary() * 0.20 + (teamSize * 500); 
	}
	
	public void conductMeeting() {
		System.out.println(getName() + " is conducting a meeting with "+teamSize + " team members.");
	}
}

class Developer extends Employee {
	private String programmingLanguage;
	
	public Developer(String name, int age, String employeeId, double salary, String department, String programmingLanguage) {
		super(name,age,employeeId,salary,department);
		this.programmingLanguage = programmingLanguage;
	}
	
	public String getProgrammingLanguage() {
		return programmingLanguage;
	}
	
	@Override
	public void displayRole() {
		System.out.println("Role: Developer (" + programmingLanguage + ")");
	}
	
	@Override
	public double calculateBonus() {
		return getSalary() * 0.15; //15% bonus
	}
	
	public void writeCode() {
		System.out.println(getName()+ " is writing code in "+ programmingLanguage);
	}
}


public class EmployeeManagmentSystem {
	public static void main(String[] args) {
		System.out.println("=== EMPLOYEE MANAGEMENT SYSTEM ===\n");
		
		ArrayList<Employee> employees = new ArrayList<>();
		
		Employee emp1 = new Employee("Alice Smith",28, "E001",50000,"IT");
		Manager mgr1 = new Manager("Bob Johnson",35,"M001",80000,"Engineering",10);
		Developer dev1 = new Developer("Charlie",25, "D001", 60000,"IT","JAVA");
		Developer dev2 = new Developer("Ganesh",25, "D002", 65000,"IT","JAVA");
		
		employees.add(emp1);
		employees.add(mgr1);
		employees.add(dev1);
		employees.add(dev2);
		
		System.out.println("1. DISPLAYING ALL EMPLOYEES");
		for(Employee emp : employees) {
			emp.displayFullInfo();
		}
		
		System.out.println("2. Manager Specific Behavior");
		if(employees.get(1) instanceof Manager) {
			Manager manager = (Manager) employees.get(1);
			manager.conductMeeting();
		}
		
		System.out.println("\n3. Salary Summary:\n");
		HashMap<String,Double>salaryMap=new HashMap<>();
		
		for(Employee emp : employees) {
			salaryMap.put(emp.getName(), emp.getSalary());
		}
		
		System.out.println("Employee Salaries Are:");
		for(Map.Entry<String,Double> entry : salaryMap.entrySet()) {
			System.out.println(entry.getKey() + ": $" + entry.getValue());
		}
		
		//Encapsulation
		System.out.println("Before Salary Update "+dev1.getName() + " earns $ "+dev1.getSalary());
		
		dev1.setSalary(70000);
		
		System.out.println("After Salary Update "+dev1.getName() + " earns $ "+dev1.getSalary());
		
		dev1.setSalary(-80000);
		
		System.out.println("Before Invalid Salary Update "+dev1.getName() + " earns $ "+dev1.getSalary());
		
		System.out.println("\n5. Total Bonus Calcuation");
		double totalBonus = 0;
		for(Employee emp : employees) {
			double bonus = emp.calculateBonus();
			System.out.println(emp.getName() + " bonus: $ "+ bonus);
			totalBonus += bonus;
		}
		
		System.out.println("\nTotal Company Bonus : $ "+totalBonus);
		
		
		System.out.println("\n6. Company Statistics");
		System.out.println("Total Employees "+employees.size());
		
		int managerCount =0;
		int developerCount = 0;
		int employeeCount =0;
		
		for(Employee emp: employees) {
			if(emp instanceof Manager) managerCount ++;
			else if(emp instanceof Developer) developerCount++;
			else employeeCount++;
		}
		
		System.out.println("No. of Managers: "+managerCount);
		System.out.println("No. of Developer: "+developerCount);
		System.out.println("No. of Regular Employees: "+employeeCount);
		
		double totalSalary = 0;
		for(Employee emp : employees) {
			totalSalary = emp.getSalary();
		}
		System.out.println("Average Salary $"+(totalSalary/employees.size()));
	}
}
