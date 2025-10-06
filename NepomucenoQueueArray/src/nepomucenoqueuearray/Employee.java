/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nepomucenoqueuearray;

/**
 *
 * @author User
 */
public class Employee {
    Employee[] employee;
    String ID;
    String name;
    double Salary;

    public Employee(Employee[] employee, String ID, String name, double Salary) {
        this.employee = employee;
        this.ID = ID;
        this.name = name;
        this.Salary = Salary;
    }

    public Employee[] getEmployee() {
        return employee;
    }

    public void setEmployee(Employee[] employee) {
        this.employee = employee;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double Salary) {
        this.Salary = Salary;
    }

    @Override
    public String toString() {
        return "Employee{" + "employee=" + employee + ", ID=" + ID + ", name=" + name + ", Salary%" + Salary + '}';
    }
    
    
    
}
