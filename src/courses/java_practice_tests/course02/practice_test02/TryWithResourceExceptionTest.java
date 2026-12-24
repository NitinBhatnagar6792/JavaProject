package courses.java_practice_tests.course02.practice_test02;

class MyAutoCloseableResource implements AutoCloseable {
    @Override
    public void close() throws Exception {
        System.out.println( "close() method called" );
        throw new RuntimeException();
    }
}

public class TryWithResourceExceptionTest {

    public static void main( String[] args ) {
        try ( MyAutoCloseableResource res = new MyAutoCloseableResource() ) {
            System.out.println( "In try...with resource block" );
            throw new Exception();
        } catch ( Exception e ) {
            System.out.println( "In catch block" );
            System.out.println("========================================");
            System.out.println("e.getSuppressed()[0]="+e.getSuppressed()[0]);
        }
        System.out.println("========================================");
        System.out.println("Key takeaway 01: The try-with-resources mechanism ensures that the close() method is called before the catch block executes.");
        System.out.println("Key takeaway 02: However the RuntimeException thrown from close() method is supressed in catch block.");
    }
}
