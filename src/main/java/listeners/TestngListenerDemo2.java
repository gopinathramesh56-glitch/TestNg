package listeners;

import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(listeners.TestngListeners.class)
public class TestngListenerDemo2 {

    @Test
    public void testMethod4() {
        System.out.println("I am inside test 4");
    }

    @Test
    public void testMethod5() {
        System.out.println("I am inside test 5");
        assert false; // Fail
    }

    @Test
    public void testMethod6() {
        System.out.println("I am inside test 6");
        throw new SkipException("this test is skipped"); // Skip
    }
}
