package org.universidad.model.employee;


/**
 * Clase que representa a un empleado en la universidad.
 * Contiene información básica como nombre, identificación, edad, turno, posición y salario.
 */
public class Employee {

    // Atributos de la clase Employee
    private int id;
    private String name;
    private long identification;
    private int age;
    private EmployeeShift shift;
    private String position;
    private double salary;
    private int workingTime;
    private double discount;
    private EmployeeDiscount employeeDiscount;

    // Constructor vacío para crear un empleado sin inicializar sus atributos
    public Employee() {}

    // getters y setters para cada atributo de la clase Employee
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {return position;}
    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {return salary;}
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public long getIdentification() {return identification;}
    public void setIdentification(long identification) {this.identification = identification;}

    public int getAge() {return age;}
    public void setAge(int age) {this.age = age;}

    public EmployeeShift getShift() {return shift;}
    public void setShift(EmployeeShift shift) {this.shift = shift;}

    public int getWorkingTime() {return workingTime;}
    public void setWorkingTime(int workingTime) {this.workingTime = workingTime;}

    public double getDiscount() {return discount;}
    public void setDiscount(double discount) {this.discount = discount;}

    public EmployeeDiscount getEmployeeDiscount() {return employeeDiscount;}
    public void setEmployeeDiscount(EmployeeDiscount employeeDiscount) {this.employeeDiscount = employeeDiscount;}
}
