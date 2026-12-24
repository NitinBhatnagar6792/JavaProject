package courses.java_practice_tests.course02.practice_test02;

public class VarKeywordTest {

	public static void main(String[] args) {
		var x = 10;             // Compiler knows int
		var y = "Java";          // Compiler knows String

		System.out.printf("x=%d,y=%s %n", x,y);
		
		// 1. Multiple variables cannot be declared in a single statement with var
		
		//var p=10, q= 20; // error => 'var' is not allowed in a compound declaration
		
		int p=10, q=20; // this is allowed
		System.out.printf("p=%d,q=%d %n", p,q);
		
		// 2. In below code Compiler doesn't know the target array type hence give compilation error
		//var a = {6}; // error => Array initializer needs an explicit target-type
		
		//Below is the fix for it
		var a = new int[] {6};
		System.out.println("a="+a);
		
		// var a1[] = new int[] {1}; // error => 'var' is not allowed as an element type of an array
	}

}
