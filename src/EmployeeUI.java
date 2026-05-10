import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmployeeUI extends JFrame {

    JTextField nameField;
    JTextField emailField;
    JTextField deptField;
    JTextField salaryField;
    JTextField phoneField;

    JButton addBtn;
    JButton deleteBtn;

    JTable table;
    DefaultTableModel model;

    int selectedId = -1;

    public EmployeeUI() {

        setTitle("Employee Management System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        // ===== TITLE =====
        JLabel title = new JLabel("Employee Management System");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Employee"));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // NAME
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);

        // EMAIL
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        emailField = new JTextField(20);
        formPanel.add(emailField, gbc);

        // DEPARTMENT
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Department:"), gbc);

        gbc.gridx = 1;
        deptField = new JTextField(20);
        formPanel.add(deptField, gbc);

        // SALARY
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Salary:"), gbc);

        gbc.gridx = 1;
        salaryField = new JTextField(20);
        formPanel.add(salaryField, gbc);

        // PHONE
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Phone:"), gbc);

        gbc.gridx = 1;
        phoneField = new JTextField(20);
        formPanel.add(phoneField, gbc);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();

        addBtn = new JButton("Add Employee");
        deleteBtn = new JButton("Delete");

        addBtn.setBackground(new Color(52,152,219));
        addBtn.setForeground(Color.WHITE);

        deleteBtn.setBackground(new Color(231,76,60));
        deleteBtn.setForeground(Color.WHITE);

        buttonPanel.add(addBtn);
        buttonPanel.add(deleteBtn);

        gbc.gridx = 1;
        gbc.gridy = 5;

        formPanel.add(buttonPanel, gbc);

        mainPanel.add(formPanel, BorderLayout.WEST);

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Name",
                        "Email",
                        "Department",
                        "Salary",
                        "Phone"
                }, 0
        );

        table = new JTable(model);

        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // ===== LOAD DATA =====
        loadTable();

        // ===== ADD BUTTON =====
        addBtn.addActionListener(e -> {

            try {

                Employee emp = new Employee(
                        nameField.getText(),
                        emailField.getText(),
                        deptField.getText(),
                        Double.parseDouble(salaryField.getText()),
                        phoneField.getText()
                );

                EmployeeDAO.addEmployee(emp);

                clearFields();

                loadTable();

                JOptionPane.showMessageDialog(null,
                        "Employee Added Successfully");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null,
                        "Enter valid data");
            }
        });

        // ===== TABLE CLICK =====
        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if(row >= 0) {

                selectedId = Integer.parseInt(
                        model.getValueAt(row, 0).toString()
                );

                nameField.setText(
                        model.getValueAt(row,1).toString()
                );

                emailField.setText(
                        model.getValueAt(row,2).toString()
                );

                deptField.setText(
                        model.getValueAt(row,3).toString()
                );

                salaryField.setText(
                        model.getValueAt(row,4).toString()
                );

                phoneField.setText(
                        model.getValueAt(row,5).toString()
                );
            }
        });

        // ===== DELETE BUTTON =====
        deleteBtn.addActionListener(e -> {

            if(selectedId != -1) {

                EmployeeDAO.deleteEmployee(selectedId);

                clearFields();

                loadTable();

                JOptionPane.showMessageDialog(null,
                        "Employee Deleted");
            }
        });

        setVisible(true);
    }

    // ===== LOAD TABLE =====
    void loadTable() {

        model.setRowCount(0);

        for(Employee e : EmployeeDAO.getAllEmployees()) {

            model.addRow(new Object[]{

                    e.getId(),
                    e.getName(),
                    e.getEmail(),
                    e.getDepartment(),
                    e.getSalary(),
                    e.getPhone()
            });
        }
    }

    // ===== CLEAR =====
    void clearFields() {

        nameField.setText("");
        emailField.setText("");
        deptField.setText("");
        salaryField.setText("");
        phoneField.setText("");
    }

    // ===== MAIN =====
    public static void main(String[] args) {

        new EmployeeUI();
    }
}