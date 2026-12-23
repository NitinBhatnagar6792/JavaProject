package courses.java_practice_tests.course02.practice_test02;

import java.util.function.Consumer;
import java.util.stream.Stream;

public class UnderscoreVarNameTest {

	public static void main(String[] args) {
		testVariableNaming();
	}
	
	private static void testVariableNaming() {
		var _ = 3;
		var $ = 7;
		System.out.println( "$="+$ );
		// Below line gives compilation error => Syntax error on token "_", invalid Expression
		//System.out.println( "_="+_ );
		System.out.println("Key takeaway: _ is an unnamed variable, so it cannot be referenced.");
		System.out.println("=== Further examples ==");
		/*
		 * Java 22 introduced _ to explicitly indicate that the variable is intentionally unused.
		 * This is particularly useful with:
			- Lambda parameters
			- Exception parameters
			- Loop variables
			- Record patterns
		 */
		
		// Lambda parameters
		System.out.println("#1. Lambda parameters");
		Consumer<Integer> someConsumer = (_) -> {
			System.out.println("not using passed argument so declaring it as _");
		};
		Stream.of(1).forEach(someConsumer);
		
		// Loop Variable
		System.out.println("#2. Loop Variable");
		int[] numbers = {10, 20};
		for (int _ : numbers) {
		    System.out.println("Processing number");
		}
	
		// Exception parameters
		System.out.println("#3. Exception parameters");
		try {
			throw new Exception("some exception");
		} catch (Exception _) {
			System.out.println("Not using the catch exception variable so using _");
		}
		
		// Record patterns
		System.out.println("#4. Record patterns");
		record Employee(String name, int age, String department) {}
		Employee emp = new Employee("Joe Doe", 45, "IT");
		if (emp instanceof Employee(String name, _, String department)) {
		    System.out.println("Name: " + name);
		    System.out.println("Department: " + department);
		}
	}

}
