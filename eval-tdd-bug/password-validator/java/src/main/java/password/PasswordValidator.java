package password;


public class PasswordValidator {

    private final List<PasswordError> validate(String password);



    boolean isValid(String password) {
        return password.length() >= 8;
    }
    boolean passwordMaj(String password) {
        return password.Maj() > 1;
    }
    boolean passwordMin(String password) {
        return password.Min() > 1;
    }
    boolean passwordNumber(String password) {
        return password.Number() > 1;
    }
    boolean passwordChar(String password) {
        return  password.Char() > 1;
    }


}