package courses.java_practice_tests.course02.practice_test01;

import java.util.stream.Stream;

public class StreamCollectorTest {

	public static void main(String[] args) {
		// What is the output of the given code fragment?
		//Sequential Stream
		StringBuilder result01 = Stream.of("a", "b", "c", "d")
				.collect(
						() -> new StringBuilder("#"), 	// supplier
						StringBuilder::append,        	// accumulator
						(a, b) -> {						// combiner
							System.out.printf("combiner a=%s, b=%s\n",a,b); // this will not get called
							a.append(b); 
						}
				);
		System.out.println("result01="+result01);

		System.out.println("Key takeaway01 - In Sequential stream combiner is not called, supplier is called once");
		//With Parallel Stream
		StringBuilder result02 = Stream.of("a", "b", "c", "d")
				.parallel()
				.collect(
						() -> new StringBuilder("#"), 	// supplier
						StringBuilder::append,        	// accumulator
						(a, b) -> { 					// combiner
							System.out.printf("combiner a=%s, b=%s\n",a,b);
							a.append(b);
							// collect() method expects the combiner to merge the second partial 
							// result into the first partial result.
							// b.append(a); <-This will not work 
						}
				);
		System.out.println("result02="+result02);
		System.out.println("Key takeaway02 - In parallel stream supplier & combiner can get called multiple times");
		
	}
	/**
	 * 	Program output is as below
			result01=#abcd
			Key takeaway01 - In Sequential stream combiner is not called, supplier is called once
			combiner a=#c, b=#d
			combiner a=#a, b=#b
			combiner a=#a#b, b=#c#d
			result02=#a#b#c#d
			Key takeaway02 - In Parallel stream supplier & combiner can get called multiple times
	 */
}
