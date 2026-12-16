package courses.java_practice_tests.course02.practice_test01;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathsGetNameTest {
	
	public static void main(String[] args) {
		
		// Test usage of Paths.get(), path.getNameCount() & path.getName(j)
		getNameTest();
	}
	
	public static void getNameTest() {
		Path path =  Paths.get("C:\\home\\joe\\foo");
		System.out.println("path="+path);
		/**
		 * getName(i) Returns the path element corresponding to the specified index.
		 * The ith element is the path element closest to the root.
		 */
		System.out.println("path.getName(0)="+path.getName(0));
		
		System.out.println("===========================================");
		int totalPathNames = path.getNameCount();
		System.out.println("totalPathNames = "+totalPathNames);
		for (int j=0; j< totalPathNames; j++) {
			/**
			 * %n is platform-independent end-of-line (newline) character
			 * %n automatically resolves to System.lineSeparator()
			 * so we can use it instead of \r\n
			 */
			System.out.printf("path.getName(%d) = %s %n", j, path.getName(j));
		}
	}

}
