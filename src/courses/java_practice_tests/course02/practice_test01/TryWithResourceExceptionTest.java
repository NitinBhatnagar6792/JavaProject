package courses.java_practice_tests.course02.practice_test01;

import java.io.IOException;

class MyResource implements AutoCloseable {

	public void close() throws Exception {
		System.out.println("Inside MyResource::close() method");
		throw new IOException();
	}
}

public class TryWithResourceExceptionTest {

	
	public static void main(String[] args) {
		System.out.println("main() method -start");
		boolean callTryWithResource = true;
		if (callTryWithResource) {
			test();
		} else {
			testOldway();
		}
		System.out.println("main() method -end");
	}

	/**
	 * The key point is that the IOException thrown by MyResource.close() is not lost.
	 * It is suppressed because another exception (RuntimeException) was already thrown
	 *  inside the try block.
	 */
    private static void test() {
    	System.out.println("test() method - start");
		// What is the given program's output?
		try (MyResource resource = new MyResource()) {
			System.out.println("Inside try with resourse block");
			throw new RuntimeException();
		} catch (Exception e) {
			System.out.println(e);
            // Print suppressed exceptions
            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("Suppressed: " + suppressed);
            }
		}
    	System.out.println("test() method - end");
    }
    
    /**
     * This method mocks the behaviour of the above test() method which used try with resource
     * This implementation is primarily an educational demonstration, 
     * not a recommended replacement for try-with-resources
     */
	private static void testOldway() {

        System.out.println("testOldway() method - start");

        MyResource resource = new MyResource();

        try {
            try {
                System.out.println("inside try block");
                throw new RuntimeException();
            } catch (Exception e) {

                // Manually invoke close()
                try {
                    resource.close();
                } catch (Exception e1) {

                    // Attach close() exception to primary exception
                    e.addSuppressed(e1);
                }

                // Rethrow the primary exception
                throw e;
            }

        } catch (Exception e) {

            System.out.println(e);

            // Print suppressed exceptions
            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("Suppressed: " + suppressed);
            }
        }

        System.out.println("testOldway() method - end");
    }

}

/**
================Output when callTryWithResource = true===================
	main() method -start
	test() method - start
	Inside try with resourse block
	Inside MyResource::close() method
	java.lang.RuntimeException
	Suppressed: java.io.IOException
	test() method - end
	main() method -end
================Output when callTryWithResource = false===================
	main() method -start
	testOldway() method - start
	inside try block
	Inside MyResource::close() method
	java.lang.RuntimeException
	Suppressed: java.io.IOException
	testOldway() method - end
	main() method -end
**/