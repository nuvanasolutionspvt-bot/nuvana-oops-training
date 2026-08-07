import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        EmployeeRepository repo = new EmployeeRepository();
        repo.createEmployeeTable();

        EmployeeDirectory directory = new EmployeeDirectory();
        SalaryCalculator calculator = new SalaryCalculator();
        EmployeePerformance performance = new EmployeePerformance();

        
        for (Employee emp : repo.getAllEmployees()) {
            directory.addEmployee(emp);
        }

       
        if (repo.getAllEmployees().isEmpty()) {
            Employee e1 = new Employee(101, "Shabaz", "IT", "Java Developer", "shabaz@gmail.com", 50000.0, 4, 50000.0, 85, 90, 88);
            Employee e2 = new Employee(102, "Ali", "HR", "HR Manager", "ali@gmail.com", 60000.0, 2, 60000.0, 78, 82, 80);
            
            directory.addEmployee(e1);
            repo.insertEmployee(e1);

            directory.addEmployee(e2);
            repo.insertEmployee(e2);
        }

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("      EMPLOYEE MANAGEMENT SYSTEM        ");
            System.out.println("========================================");
            System.out.println("1. Display All Employees");
            System.out.println("2. Display Department Wise");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Search Employee By Name");
            System.out.println("5. Display Salary Slip");
            System.out.println("6. Display Performance Report");
            System.out.println("7. Add New Employee");
            System.out.println("8. Exit");
            System.out.print("Enter Choice (1-8): ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    directory.displayAllEmployees();
                    break;

                case 2:
                    System.out.print("Enter Department Name: ");
                    String dept = sc.nextLine();
                    directory.displayDepartmentWise(dept);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    directory.searchById(id);
                    break;

                case 4:
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    directory.searchByPartialName(name);
                    break;

                case 5:
                    System.out.print("Enter Employee ID for Salary Slip: ");
                    int salaryId = sc.nextInt();
                    Employee empSalary = directory.searchEmployeeObject(salaryId);
                    if (empSalary != null) {
                        calculator.displaySalarySlip(empSalary);
                    } else {
                        System.out.println("Error: Employee Not Found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Employee ID for Appraisal Report: ");
                    int perfId = sc.nextInt();
                    Employee empPerf = directory.searchEmployeeObject(perfId);
                    if (empPerf != null) {
                        performance.displayPerformance(empPerf);
                    } else {
                        System.out.println("Error: Employee Not Found!");
                    }
                    break;

                case 7:
                    
                    System.out.println("\n--- Enter New Employee Details ---");
                    System.out.print("Employee ID: ");
                    int newId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Department: ");
                    String newDept = sc.nextLine();

                    System.out.print("Designation: ");
                    String newDesg = sc.nextLine();

                    System.out.print("Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Basic Salary: ");
                    double newSalary = sc.nextDouble();

                    System.out.print("Overtime Hours: ");
                    int newOt = sc.nextInt();

                    System.out.print("Quality Score (0-100): ");
                    int qScore = sc.nextInt();

                    System.out.print("Attendance Score (0-100): ");
                    int aScore = sc.nextInt();

                    System.out.print("Teamwork Score (0-100): ");
                    int tScore = sc.nextInt();

                    Employee newEmp = new Employee(newId, newName, newDept, newDesg, newEmail, 
                                                   newSalary, newOt, newSalary, qScore, aScore, tScore);

                    directory.addEmployee(newEmp);
                    repo.insertEmployee(newEmp); 
                    break;

                case 8:
                    System.out.println("\nThank you for using Employee System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please select between 1 and 8.");
            }

        } while (choice != 8);

        sc.close();
    }
}