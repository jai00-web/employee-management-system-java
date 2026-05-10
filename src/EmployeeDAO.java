import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // ===== ADD EMPLOYEE =====
    public static void addEmployee(Employee e) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employees(name, email, department, salary, phone) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getPhone());

            ps.executeUpdate();

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ===== GET ALL EMPLOYEES =====
    public static List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employees";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getString("phone")
                );

                list.add(e);
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    // ===== DELETE EMPLOYEE =====
    public static void deleteEmployee(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM employees WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}