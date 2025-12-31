package model;


	public class employee {

	    private int id;
	    private String name;
	    private String department;
	    private String designation;
	    private double salary;
	    private String salaryBand;

	    // Constructors
	    public employee() {}

	    public employee(int id, String name, String department, String designation, double salary) {
	        this.id = id;
	        this.name = name;
	        this.department = department;
	        this.designation = designation;
	        this.salary = salary;
	        this.salaryBand = calculateSalaryBand(salary);
	    }

	    // Salary Band Logic
	    private String calculateSalaryBand(double salary) {
	        if (salary < 30000) return "LOW";
	        else if (salary <= 70000) return "MEDIUM";
	        else return "HIGH";
	    }

	    // Getters & Setters
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getDepartment() { return department; }
	    public void setDepartment(String department) { this.department = department; }

	    public String getDesignation() {
	        if(salary<30000)return "Trainee Develpor";
	        else if(salary<=70000)return "Senior Developer";
	        else return "Team lead";
	    }
	    public void setDesignation(String designation) { this.designation = designation; }

	    public double getSalary() { return salary; }
	    public void setSalary(double salary) {
	        this.salary = salary;
	        this.salaryBand = calculateSalaryBand(salary);
	    }

	    public String getSalaryBand() { return salaryBand; }

	}


	


