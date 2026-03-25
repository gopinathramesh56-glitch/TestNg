package listeners;

import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(listeners.TestngListeners.class)
public class TestngListenerDemo {

    @Test
    public void testMethod1() {
        System.out.println("I am inside test 1");
    }

    @Test
    public void testMethod2() {
        System.out.println("I am inside test 2");
        assert false; // Fail
    }

    @Test
    public void testMethod3() {
        System.out.println("I am inside test 3");
        throw new SkipException("this test is skipped"); // Skip
    }
}
