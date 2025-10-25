package model;

public class ValidationExecption extends Exception{
    public ValidationExecption(String message){
        super(message);
    }
    public ValidationExecption(){
        super("Data Validation Failed");
    }

}
