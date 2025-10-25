package util;

import model.LoginRequest;
import model.ValidationExecption;

public class ValidateUtil {
    public static void validate(LoginRequest loginRequest) throws ValidationExecption {
        if(loginRequest.username() == null){
            throw new NullPointerException("username is required");
        } else if(loginRequest.username().isBlank()){
            throw new ValidationExecption("username is required");
        }
        if(loginRequest.password() == null){
            throw new NullPointerException("password is required");
        } else if(loginRequest.password().isBlank()){
            throw new ValidationExecption("password is required");
        }

        if(loginRequest.password().length() < 8){
            throw new ValidationExecption("the password length should be minimum 8 characters");
        } else if(loginRequest.password().length() > 32){
            throw new ValidationExecption("the password length should be maximum 32 characters");
        }

    }
}
