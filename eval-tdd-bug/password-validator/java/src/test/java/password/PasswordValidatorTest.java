package password;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class PasswordValidatorTest {

    @BeforeEach
    void setUp() {
        User user = new User();
    }

    @Test
    void should_password_has_8_char() {
        assertThat((password.lenght)).isEqualt(user);
    }

    @Test
    void should_password_has_1_majuscule(){
        assertThat((password.Maj)).isEqualt(user);
    }

    @Test
    void should_password_has_1_minuscule(){
        assertThat((password.Min)).isEqualt(user);
    }


    @Test
    void should_password_has_1_number(){
        assertThat((password.Number)).isEqualt(user);
    }

    @Test
    void should_password_has_1_special_char(){
        assertThat((password.Char)).isEqualt(user);

    }
}