import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class EmployeeRepository {

    private static final String DB_URL = "jdbc:sqlite:employees.db";

   
    public void createEmployeeTable() {
        String sql = "CREATE TABLE IF NOT EXISTS employees (\n"
                + " employeeId INTEGER PRIMARY KEY,\n"
                + " name TEXT NOT NULL,\n"
                + " department TEXT NOT NULL,\n"
                + " designation TEXT NOT NULL,\n"
                + " email TEXT NOT NULL UNIQUE,\n"
                + " basicSalary REAL NOT NULL,\n"
                + " overtimeHours INTEGER NOT NULL,\n"
                + " currentSalary REAL NOT NULL,\n"
                + " qualityScore INTEGER NOT NULL,\n"
                + " attendanceScore INTEGER NOT NULL,\n"
                + " teamworkScore INTEGER NOT NULL\n"
                + " );";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Employee database table ready!");
        } catch (SQLException e) {
            System.out.println("Database Error (Create Table): " + e.getMessage());
        }
    }

    
    public void insertEmployee(Employee emp) {
        String sql = "INSERT INTO employees(employeeId, name, department, designation, email, "
                   + "basicSalary, overtimeHours, currentSalary, qualityScore, attendanceScore, teamworkScore) "
                   + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, emp.getEmployeeId());
            pstmt.setString(2, emp.getName());
            pstmt.setString(3, emp.getDepartment());
            pstmt.setString(4, emp.getDesignation());
            pstmt.setString(5, emp.getEmail());
            pstmt.setDouble(6, emp.getBasicSalary());
            pstmt.setInt(7, emp.getOvertimeHours());
            pstmt.setDouble(8, emp.getCurrentSalary());
            pstmt.setInt(9, emp.getQualityScore());
            pstmt.setInt(10, emp.getAttendanceScore());
            pstmt.setInt(11, emp.getTeamworkScore());

            pstmt.executeUpdate();
            System.out.println("Employee " + emp.getName() + " saved to database!");

        } catch (SQLException e) {
            System.out.println("Database Error (Insert): " + e.getMessage());
        }
    }

  
    public ArrayList<Employee> getAllEmployees() {
        ArrayList<Employee> employeeList = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("employeeId"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getString("email"),
                        rs.getDouble("basicSalary"),
                        rs.getInt("overtimeHours"),
                        rs.getDouble("currentSalary"),
                        rs.getInt("qualityScore"),
                        rs.getInt("attendanceScore"),
                        rs.getInt("teamworkScore")
                );
                employeeList.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("Database Error (Fetch All): " + e.getMessage());
        }

        return employeeList;
    }
}