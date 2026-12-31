package courses.java_practice_tests.course02.practice_test03;

import java.util.List;

public class StreamsTest {

	public static void main(String[] args) {
		
		// Test Stream forEachOrdered() method on parallel stream
		testForEachOrdered();

	}

	// Test Stream forEachOrdered() method on parallel stream
	private static void testForEachOrdered() {
		
		var colors = List.of(
                "1. Red",
                "2. Blue",
                "3. Orange",
                "4. White",
                "5. Grey");
		
		System.out.println("========================================");
		System.out.println("#parallelStream with parallelStream");
		colors.parallelStream()
        .forEachOrdered( color -> System.out.print( color + ", " ) );
		
		System.out.println("");
		System.out.println("========================================");

		System.out.println("#parallelStream without parallelStream");
		colors.parallelStream()
        .forEach( color -> System.out.print( color + ", " ) );
		
		System.out.println("");
		System.out.println("========================================");
		System.out.println("key takeaway :forEachOrdered() - preserves the encounter order of even for parallel stream");
		System.out.println("key takeaway :forEach() - does not preserves the encounter order for parallel stream");
		
	}
}
