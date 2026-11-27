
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
    void should_password_has_8_caracters() {
        User user = new User();
        assertThat((eightCaractere)).isEqualt(user);

    }

    @Test
    void should_password_has_1_majuscule(){

    }

    @Test
    void should_password_has_1_minuscule(){

    }


    @Test
    void should_password_has_chiffre(){

    }

    @Test
    void should_password_has_special_char(){

    }



}