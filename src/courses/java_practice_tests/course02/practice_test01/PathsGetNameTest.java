package courses.java_practice_tests.course02.practice_test01;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathsGetNameTest {
	
	public static void main(String[] args) {
		
		// Test usage of Paths.get(), path.getNameCount() & path.getName(j)

		Path path =  Paths.get("C:\\home\\joe\\foo");
		System.out.println("path="+path);
		/**
		 * getName(i) Returns the path element corresponding to the specified index.
		 * The ith element is the path element closest to the root.
		 */
		System.out.println("path.getName(0)="+path.getName(0));
		
		
		System.out.println("==================== Windows =======================");
		getNameTest("C:\\home\\joe\\foo"); 		// Windows
		System.out.println("==================== Linux =======================");
		getNameTest("/home/joe/foo"); 			// Linux
		System.out.println("==================== Relative =======================");
		getNameTest("home/joe/foo"); 			// Relative

		System.out.println("===========================================");
		System.out.println("Key takeaway - The root (C:\\ in Windows) is not counted by getNameCount().");
	}
	
	public static void getNameTest(String strPath) {
		Path path =  Paths.get(strPath);
		System.out.println("path="+path);
		/**
		 * Java treats the root component and the name elements as two different parts of a path.
		 * Separating the root from the names provides a consistent API across these filesystem structures.
		 */
		Path rootPath = path.getRoot();
		System.out.println("rootPath = "+rootPath);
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
