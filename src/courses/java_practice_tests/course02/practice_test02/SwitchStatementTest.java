package courses.java_practice_tests.course02.practice_test02;

/*
 * Java interview revision – Remember these rules
	1. case ... : supports fall-through.
	2. case ... -> does not support fall-through.
	3. Pattern matching with case Type variable: cannot fall through into another pattern label.
	4. break exits a switch statement.
	5. yield returns a value from a switch expression.
	6. Arrow syntax works with both switch statements and switch expressions.
 */

public class SwitchStatementTest {

	public static void main(String[] args) {
		
		Object object = "Java21";
		
		// Below code will give compilation error => "Illegal fall-through to a pattern"
		/*
		switch ( object ) {
		    case Character c:
		        System.out.println( "Character" );
		    case String s:
		        System.out.println( "String" );
		    case Long l:
		        System.out.println( "Long" );
		    default:
		        System.out.println( "default" );
		}
		*/
		System.out.println("In traditional switch statements, colon labels allow fall-through.");
		System.out.println("However, with pattern matching, Java restricts this behaviour.");
		System.out.println("Reason: Think logially once object is casted to say String it cannot be casted to Long");
		System.out.println("===================================");
		
		// Fix01(Java21): Insert break statement before starting next case
		System.out.println("Fix01(Java21): Insert break statement before starting next case");
		switch ( object ) {
	    case Character c:
	        System.out.println( "Character" );
	        break;
	    case String s:
	        System.out.println( "String:"+s );
	        break;
	    case Long l:
	        System.out.println( "Long" );
	        break;
	    default:
	        System.out.println( "default" );
	}
		// Fix02(Java25) replace : with ->
		System.out.println("Fix02(Java25) replace : with ->");
		switch ( object ) {
		    case Character c ->
		        System.out.println( "Character" );
		    case String s ->
		        System.out.println( "String:"+s );
		    case Long l ->
		        System.out.println( "Long" );
		    default ->
		        System.out.println( "default" );
		}
		System.out.println("===================================");
		System.out.println("Fix02 is considered better as it make code more readable and understandable");
	}

}
