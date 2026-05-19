package proga1;
import org.junit.Test;
import static org.junit.Assert.*;

public class UnitTest {

    private Login validLogin() {
        return new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
    }

    // --- checkUserName ---

    @Test
    public void testUsernameCorrectlyFormatted() {
        Login login = new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testUsernameIncorrectlyFormatted() {
        Login login = new Login("John", "Doe", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(login.checkUserName());
    }

    // --- checkPasswordComplexity ---

    @Test
    public void testPasswordMeetsComplexityRequirements() {
        Login login = new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordDoesNotMeetComplexityRequirements() {
        Login login = new Login("John", "Doe", "kyl_1", "password", "+27838968976");
        assertFalse(login.checkPasswordComplexity());
    }

    // --- checkCellPhoneNumber ---

    @Test
    public void testCellPhoneNumberCorrectlyFormatted() {
        Login login = new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneNumberIncorrectlyFormatted() {
        Login login = new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "08966553");
        assertFalse(login.checkCellPhoneNumber());
    }

    // --- loginUser ---

    @Test
    public void testLoginSuccessful() {
        Login login = validLogin();
        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFailed() {
        Login login = validLogin();
        assertFalse(login.loginUser("kyl_1", "wrongpassword"));
    }

    // --- returnLoginStatus ---

    @Test
    public void testReturnLoginStatusSuccess() {
        Login login = validLogin();
        assertEquals(
            "Welcome John Doe it is great to see you.",
            login.returnLoginStatus("kyl_1", "Ch&&sec@ke99!")
        );
    }

    @Test
    public void testReturnLoginStatusFailed() {
        Login login = validLogin();
        assertEquals(
            "Username or password incorrect, please try again.",
            login.returnLoginStatus("kyl_1", "wrongpassword")
        );
    }

    // --- registerUser ---

    @Test
    public void testRegisterUserUsernameInvalid() {
        Login login = new Login("John", "Doe", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertEquals(
            "Username is not correctly formatted; please ensure that your username " +
            "contains an underscore and is no more than five characters in length.",
            login.registerUser()
        );
    }

    @Test
    public void testRegisterUserPasswordInvalid() {
        Login login = new Login("John", "Doe", "kyl_1", "password", "+27838968976");
        assertEquals(
            "Password is not correctly formatted; please ensure that the password " +
            "contains at least eight characters, a capital letter, a number, and a special character.",
            login.registerUser()
        );
    }

    @Test
    public void testRegisterUserCellPhoneInvalid() {
        Login login = new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "08966553");
        assertEquals(
            "Cell number is incorrectly formatted or does not contain an international code; " +
            "please correct the number and try again.",
            login.registerUser()
        );
    }
}