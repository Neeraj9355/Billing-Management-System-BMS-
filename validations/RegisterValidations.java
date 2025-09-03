package validations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Neeraj Sharma
 */

public class RegisterValidations {
    private Pattern name,email,password,phonNo;
    private Matcher matcher;
    
    String namePattern = "^[a-zA-Z ]{3,30}$";
    String emailPattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9]+\\.[a-z]{2,10}$";
    String passwordPattern = "^[a-zA-Z0-9@#%+_.]{5,20}$";
    String phoneNoPattern = "^[0-9]{10}$";
    
    public RegisterValidations(){
        name = Pattern.compile(namePattern);
        email = Pattern.compile(emailPattern);
        password = Pattern.compile(passwordPattern);
        phonNo = Pattern.compile(phoneNoPattern);
    }
    public boolean nameValidations(String userName){
        matcher = name.matcher(userName);
        return matcher.matches();
    }
    public boolean emailValidations(String userEmail){
       matcher = email.matcher(userEmail);
       return matcher.matches();
    }
    public boolean passwordValidations(String userPassword){
        matcher = password.matcher(userPassword);
        return matcher.matches();
    }
    public boolean phoneNoValidations(String userPhoneNo){
        matcher = phonNo.matcher(userPhoneNo);
        return matcher.matches();
    }
}
