package courses.java_practice_tests.course02.practice_test01;

public class InnerClassTest01 {

	class A {
		
	}
	
	static class B {
		
	}
	
	public static void main(String[] args) {
		
		// Ways of creating instance of inner classes A & B
		
		A a1 = new InnerClassTest01().new A();
		
		B b1  = new B();
		
		B b2 = new InnerClassTest01.B();
		
		// below resuts in error => Illegal enclosing instance specification for type InnerClassTest01.B
		//B b3 = new InnerClassTest01().new B();

	}

}
