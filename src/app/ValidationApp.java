package app;

import model.LoginRequest;
import model.ValidationExecption;
import util.ValidateUtil;

public class ValidationApp {
    public static void main(String[] args) {
        LoginRequest loginRequest = new LoginRequest(null, null);

        try {
            ValidateUtil.validate(loginRequest);
        } catch (ValidationExecption | NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
