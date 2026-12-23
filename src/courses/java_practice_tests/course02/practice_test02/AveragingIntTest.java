package courses.java_practice_tests.course02.practice_test02;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AveragingIntTest {

	public static void main(String[] args) {
		Stream<Integer> integers = Stream.of( 1, 2, 3, 4 );
		 
		double average = integers.collect( Collectors.averagingInt( i -> i ) );
		System.out.println( "average of numbers is:"+average );
		System.out.println("Key takeaway: Collectors.averagingInt() returns Double and not Integer so no rounding issue from double to int is needed");
	}

}
