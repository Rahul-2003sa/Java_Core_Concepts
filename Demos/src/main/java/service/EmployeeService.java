package service;

import dao.EmployeeDAO;
import model.Employee;

public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void createEmployee(Employee emp) {
        dao.addEmployee(emp);
        System.out.println("Employee profile created successfully!");
    }

    public void showAllEmployees() {
        if (dao.getAllEmployees().isEmpty()) {
            System.out.println("No employees available!");
            return;
        }
        dao.getAllEmployees().forEach(emp -> {
            emp.display();
            System.out.println("-------------------");
        });
    }

    public void raiseSalary(int empId, double increment) throws Exception {
        Employee emp = dao.findEmployeeById(empId);
        if (emp == null) throw new Exception("Employee not found!");
        emp.setSalary(emp.getSalary() + increment);
        System.out.println("Salary raised successfully!");
    }

    public void reduceSalary(int empId, double decrement) throws Exception {
        Employee emp = dao.findEmployeeById(empId);
        if (emp == null) throw new Exception("Employee not found!");
        if (emp.getSalary() - decrement < 0) throw new Exception("Salary cannot be negative!");
        emp.setSalary(emp.getSalary() - decrement);
        System.out.println("Salary reduced successfully!");
    }

    public void deleteEmployee(int empId) throws Exception {
        if (!dao.deleteEmployee(empId)) {
            throw new Exception("Employee not found!");
        }
        System.out.println("Employee deleted successfully!");
    }
}
