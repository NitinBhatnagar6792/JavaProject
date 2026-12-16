package courses.java_practice_tests.course01.practice_test02;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

class ComparableEmployee extends Employee implements Comparable<ComparableEmployee> {

    public ComparableEmployee(int id, String name) {
    	super(id, name);
    }
	
	@Override
	public int compareTo(ComparableEmployee o) {
		return Integer.compare(getId(), o.getId());
	}
	
}

public class Employee {
    private int id;
    private String name;
 
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
 
    public int getId() {
        return id;
    }
 
    public String getName() {
        return name;
    }
    
	public static void main(String[] args) {
		// Question: What will be the output/outcome of the following code?
		
		Set<ComparableEmployee> comparableEmployeeSet = new TreeSet<>();
		comparableEmployeeSet.add(new ComparableEmployee(200, "Robot01"));
		comparableEmployeeSet.add(new ComparableEmployee(300, "Robot02"));
		comparableEmployeeSet.add(new ComparableEmployee(500, "Robot03"));

		for (ComparableEmployee comparableEmployee : comparableEmployeeSet) {
		    System.out.println(comparableEmployee.getName() + " ");
		}		
		
		Set<Employee> employeeSet = new TreeSet<>();
		 
		employeeSet.add(new Employee(200, "Bob"));
		employeeSet.add(new Employee(100, "Alice"));
		employeeSet.add(new Employee(300, "Charlie"));
		 
		for (Employee employee : employeeSet) {
		    System.out.print(employee.getName() + " ");
		}		
	}

/* output
Exception in thread "main" java.lang.ClassCastException: class courses.java_practice_tests.course01.practice_test02.Employee cannot be cast to class java.lang.Comparable (courses.java_practice_tests.course01.practice_test02.Employee is in module JavaProject of loader 'app'; java.lang.Comparable is in module java.base of loader 'bootstrap')
	at java.base/java.util.TreeMap.compare(TreeMap.java:1605)
	at java.base/java.util.TreeMap.addEntryToEmptyMap(TreeMap.java:810)
	at java.base/java.util.TreeMap.put(TreeMap.java:819)
	at java.base/java.util.TreeMap.put(TreeMap.java:568)
	at java.base/java.util.TreeSet.add(TreeSet.java:261)
	at JavaProject/courses.java_practice_tests.course01.practice_test02.Employee.main(Employee.java:27)
 */

    @SuppressWarnings("unused")
	private static void testArrayListCreation() {
    	
    	List<int[]> list = new ArrayList<>(); // OK, possible
    	// List<int> list = new ArrayList<>(); // not OK, complication error
    }

    
    @SuppressWarnings("unused")
	private static <T> void testArrayOfGenericTypePossibleOrNot(T element, int count) {

    	// Java doesn’t support the creation of Generic Arrays, 
        // and the compiler will show the following error:
    	//T[] arr = new T[count]; // not ok, complication error 
    	
    	int[] arr = new int[count]; // possible;
    	System.out.println(arr);
    }    
	
}