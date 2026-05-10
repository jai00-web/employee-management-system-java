public class Employee {

    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;
    private String phone;

    // Constructor without ID
    public Employee(String name, String email,
                    String department, double salary,
                    String phone) {

        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.phone = phone;
    }

    // Constructor with ID
    public Employee(int id, String name,
                    String email, String department,
                    double salary, String phone) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getPhone() {
        return phone;
    }
}