package courses.java_practice_tests.course02.practice_test01;

/**
 * A constructor is identified by having the same name as its class and having no return type.
 * A method can have the same name as its class, provided it declares a return type.
 */
public class ConstructorTest {
	
	int count;
	
	public ConstructorTest() {
		System.out.println("Constructor called");
	}
	
	// eclipse warning => This method has a constructor name
	public void ConstructorTest () {
		System.out.println("method called");
	}
	
	public static void main(String[] args) {
		
		ConstructorTest ct = new ConstructorTest();
		ct.ConstructorTest();
		
		System.out.println("Key takeaway: we can have a method name same as constructor");

	}

}
