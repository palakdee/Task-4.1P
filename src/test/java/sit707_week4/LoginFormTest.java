package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 */
public class LoginFormTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225167346";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Palak Deep Kaur";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login(null, null);
        System.out.println("TC1: Empty username, empty password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailEmptyUsernameAndWrongPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login(null, "xyz");
        System.out.println("TC2: Empty username, wrong password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailEmptyUsernameAndCorrectPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login(null, "ahsan_pass");
        System.out.println("TC3: Empty username, correct password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailWrongUsernameAndEmptyPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login("abc", null);
        System.out.println("TC4: Wrong username, empty password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailWrongUsernameAndWrongPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login("abc", "xyz");
        System.out.println("TC5: Wrong username, wrong password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailWrongUsernameAndCorrectPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login("abc", "ahsan_pass");
        System.out.println("TC6: Wrong username, correct password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailCorrectUsernameAndEmptyPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login("ahsan", null);
        System.out.println("TC7: Correct username, empty password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailCorrectUsernameAndWrongPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login("ahsan", "xyz");
        System.out.println("TC8: Correct username, wrong password -> " + status);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailCorrectUsernameAndCorrectPasswordAndEmptyValidationCode() {
        LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
        System.out.println("TC9 Login: Correct username, correct password -> " + status);
        Assert.assertTrue(status.isLoginSuccess());

        boolean result = LoginForm.validateCode(null);
        System.out.println("TC9 Validation: Empty validation code -> " + result);
        Assert.assertFalse(result);
    }

    @Test
    public void testFailCorrectUsernameAndCorrectPasswordAndWrongValidationCode() {
        LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
        System.out.println("TC10 Login: Correct username, correct password -> " + status);
        Assert.assertTrue(status.isLoginSuccess());

        boolean result = LoginForm.validateCode("abcd");
        System.out.println("TC10 Validation: Wrong validation code -> " + result);
        Assert.assertFalse(result);
    }

    @Test
    public void testSuccessCorrectUsernameAndCorrectPasswordAndCorrectValidationCode() {
        LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
        System.out.println("TC11 Login: Correct username, correct password -> " + status);
        Assert.assertTrue(status.isLoginSuccess());

        boolean result = LoginForm.validateCode(status.getErrorMsg());
        System.out.println("TC11 Validation: Correct validation code -> " + result);
        Assert.assertTrue(result);
    }
}