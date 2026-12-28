package courses.java_practice_tests.course02.practice_test02;

public class SwitchPatternMatchingTest {

	public static void main(String[] args) {

		// below code gives compilation error for 'case int i' => Unexpected type int, expected class or array type
		Object myVar = 0;
		String print1=switch(myVar){
		    // case int i-> "integer";
		    case Long l-> "long";
		    case String s-> "string";
		    default ->"in default case";
		};
		System.out.println("print1="+print1);
		
		// Fix is to replace case int with case Integer
		String print2=switch(myVar){
		    case Integer i-> "integer";
		    case Long l-> "long";
		    case String s-> "string";
		    default ->"";
		};
		System.out.println("print2="+print2);
		
		System.out.println("Key takeaway: Pattern matching for switch requires the use of reference types (e.g., Integer, Long, String) and not primitive types (int,long)");
		
	}

}
