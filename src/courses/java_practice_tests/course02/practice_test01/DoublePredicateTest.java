package courses.java_practice_tests.course02.practice_test01;

import java.util.function.DoublePredicate;
import java.util.function.Predicate;
import java.util.stream.DoubleStream;

public class DoublePredicateTest {

	public static void main(String[] args) {

		DoubleStream doubleStream = DoubleStream.of( 3.3, 4, 5.25, 6.66 );
		
		Predicate<Double> doublePredicate = d -> d < 5;
		// below gives complication error=> The method anyMatch(DoublePredicate) in the type DoubleStream is not applicable for the arguments (Predicate<Double>)
		//System.out.println( doubleStream.anyMatch( doublePredicate ) );		
	
		// solution is to use DoublePredicate
		DoublePredicate doublePredicate2 = d -> d < 5;
		System.out.println( doubleStream.anyMatch( doublePredicate2 ) );		
	
		System.out.println("Key takeaway: for DoubleStream we need to use DoublePredicate and not Predicate<Double>");
	}

}
