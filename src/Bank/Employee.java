public class Employee {
    private int employeeId;
    private String name;
    private double salary;
    private String department;
    private String position;
    private String employmentType;
    private String email;

    public Employee(int employeeId, String name, double salary, String department, String position, String employmentType, String email) {
        setEmployeeId(employeeId);
        setName(name);
        setSalary(salary);
        setDepartment(department);
        setPosition(position);
        setEmploymentType(employmentType);
        setEmail(email);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        if (employeeId > 1000) {
            this.employeeId = employeeId;
        } else {
            System.out.println("Employee ID must be greater than 1000");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 100000 && salary <= 500000) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be between 100k and 500k");
        }
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        if (employmentType.equalsIgnoreCase("permanent")) {
            this.employmentType = employmentType;
        } else {
            System.out.println("Only 'permanent' employment type is allowed");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void displayInfo() {
        System.out.println("Employee Details:");
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("Position: " + position);
        System.out.println("Employment Type: " + employmentType);
        System.out.println("Email: " + email);
    }

    public static void main(String[] args) {
        Employee emp = new Employee(1200, "masoyinyana", 150000, "IT", "Software Engineer", "permanent", "masoyinyana.com");
        emp.displayInfo();
        emp.setEmployeeId(900);
        emp.setSalary(700000);
        emp.setEmploymentType("contract");
    }
}
