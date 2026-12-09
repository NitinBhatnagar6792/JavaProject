package courses.java_practice_tests.course01.practice_test02;

public class PrintUtils<T1 extends CharSequence, T2 extends Number> {
    public void print(T1 input) {   // erases to print(CharSequence)
        System.out.println("EmpName: " + input);
    }

    public void print(T2 input) {   // erases to print(Number)
        System.out.println("EmpId: " + input);
    }

	public static void main(String[] args) {
		
		PrintUtils<String, Integer> printUtils = new PrintUtils<>();
		printUtils.print("Hello");
		printUtils.print(100);
	}
}

/*
* However below version will not compile due to Type erasure.
* Error: Erasure of method print(T1) is the same as another method in type PrintUtils01<T1,T2>
*/
class PrintUtils01<T1, T2> {
//    public void print(T1 input) { // erases to print(Object)
//        System.out.println("EmpName: " + input.toString());
//    }
 
//    public void print(T2 input) { // also erases to print(Object) resulting in compilation error
//        System.out.println("EmpId: " + input.toString());
//    }
}