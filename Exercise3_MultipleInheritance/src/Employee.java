import java.util.GregorianCalendar;
import java.util.Calendar;

class Employee extends Sortable {
    private String name;
    private double salary;
    private int hireday;
    private int hiremonth;
    private int hireyear;
    
    public Employee(String n, double s, int day, int month, int year) {
        name = n;
        salary = s;
        hireday = day;
        hiremonth = month;
        hireyear = year;
    }
    
    public void print() {
        System.out.println(name + " " + salary + " " + hireYear());
    }
    
    public void raiseSalary(double byPercent) {
        salary *= 1 + byPercent / 100;
    }
    
    public int hireYear() {
        return hireyear;
    }
    
    // Implementasi method compare dari abstract class Sortable
    @Override
    public int compare(Sortable b) {
        Employee eb = (Employee) b;
        if (salary < eb.salary) return -1;
        if (salary > eb.salary) return +1;
        return 0;
    }
    
    // Getter methods untuk akses dari subclass
    public String getName() { return name; }
    public double getSalary() { return salary; }
    protected void setSalary(double salary) { this.salary = salary; }
}