import com.dreamorbit.user_reg.UserRegistration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestUserRegistration {

    private static UserRegistration userRegistration;
    private static String firstName;
    private static String lastName;
    private static String number;
    private static String password;
    private static String email;


    @BeforeAll
    public static void setup() {
        userRegistration = new UserRegistration();
        firstName = "Praveen";
        lastName = "Malavalli";
        number = "9380708961";
        password = "Praveen@12";
        email = "praveen@gmail.com";

    }

    @Test
    public void testFirstName() {
        Assertions.assertTrue(userRegistration.validateFirstName(firstName), "Enter valid first name");
    }
    @Test
    public void testLastName() {
        Assertions.assertTrue(userRegistration.validateLastName(lastName), "Enter valid last name");
    }

    @Test
    public void testNumber() {
        Assertions.assertTrue(userRegistration.validateNumber(number), "Enter valid number");
    }

    @Test
    public void testPassword() {
        Assertions.assertTrue(userRegistration.validatePassword(password), "Enter valid password");
    }

    @Test
    public void testEmail() {
        Assertions.assertTrue(userRegistration.validateEmail(email), "Enter valid email");
    }
}
