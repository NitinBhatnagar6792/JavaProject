package courses.java_practice_tests.course02.practice_test03;

import java.util.Optional;
import java.util.function.Supplier;

public class OptionalTest {

	public static void main(String[] args) {

		// Test Optional or() vs orElse() method
		testOrVsOrElse();
	}
	
	// Test Optional or() vs orElse() method
	private static void testOrVsOrElse() {

		Optional<String> coffee = Optional.of("coffee");
		Optional<String> tea = Optional.of("tea");
		
		Supplier<Optional<String>> supplier = () -> {
			System.out.println("supplier called");
			return tea;
		};
		
		System.out.println("========================================");
		
		/*
		 * If the Optional on which or() method called is non-empty, it returns that Optional.
		 * If it is empty, it invokes the provided supplier and returns its result.
		 */
		System.out.println("coffee.or() \t\t= "+coffee.or(supplier));
		
		/*
		 * If the Optional on which orElse() method called is non-empty, it returns the value inside the optional.
		 * If it is empty, it returns the fallback value.
		 */
		String fallbackValue = tea.get();
		System.out.println("coffee.orElse() \t= "+coffee.orElse(fallbackValue));
		
		System.out.println("========================================");
		Optional<String>  emptyOption = Optional.empty();
		System.out.println("emptyOption.or() \t= "+emptyOption.or(supplier));
		
		System.out.println("or()     - Supplier executes only when Optional is empty");
		System.out.println("orElse() - Argument is evaluated before the method call, even when Optional has a value");
	
		System.out.println("key takeaway01: or() does lazy evaluation so its good for performance");
	
		System.out.println("========================================");
		
		System.out.println("coffee.orElseGet() \t\t= "+coffee.orElseGet(() -> supplier.get().get()));
		System.out.println("emptyOption.orElseGet() \t= "+emptyOption.orElseGet(() -> supplier.get().get()));

		System.out.println("key takeaway02: if we want lazy evaluation with orElse(), then we can use orElseGet()");
	}
	
}
