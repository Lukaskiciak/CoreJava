import org.testng.annotations.*;

public class Annotations {
    @BeforeSuite
    public void beforSuite() {
        System.out.println("This will execute before any suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("This will execute before any test");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("This will execute before any class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("This will execute before any method");
    }

    @Test(priority = 1)
    public void loginTest() {
        System.out.println("Test 1 - Login test");
    }

    @Test(priority = 2)
    public void dashboardTest() {
        System.out.println("Test 2 - Dashboard test");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After method --> Execute after each test");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After class --> Execute after each test");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After suite --> Execute after each test");
    }


}
