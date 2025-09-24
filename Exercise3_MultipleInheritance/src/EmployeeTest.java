public class EmployeeTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);
        
        System.out.println("Before sorting:");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }
        
        // Test sorting using shell_sort
        Sortable.shell_sort(staff);
        
        System.out.println("\nAfter sorting by salary:");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }
        
        // Test raise salary
        System.out.println("\nAfter 5% raise:");
        for (int i = 0; i < 3; i++) {
            staff[i].raiseSalary(5);
            staff[i].print();
        }
    }
}