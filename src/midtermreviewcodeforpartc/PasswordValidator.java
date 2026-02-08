/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermreviewcodeforpartc;
import java.util.Scanner;

/**
 * Removing the code to validate passwords that were originally in main and making it is own seperate class is a good idea because
 * It follows our OOP principles namely, encapsulation and reuseability of the password validation feature.
 * The creation of the class itself required very little changes, the original code in main already had good OOD incorperated;
 * simply had any password validation rule encapsulated in an if statement and within the confines of the while(!validPassword) loop.
 * To add a new rule, just add a new if statement or function to the loop. 
 * The class PasswordValidator is highly cohesive, doing only one thing; Password validation and has low coupling as it doesn't reference anyother
 * classes in its function. 
 * This is a test
 * @author elizabethdancy
 * @modified Ajay Prashad
 * @date 2026-01-21

 */
public class PasswordValidator {
    boolean validPassword;
    String password;
    
    public PasswordValidator(boolean Validpassword, String Password){
    validPassword = Validpassword;
    password = Password;
    }
    public String getPassword(){
        return password;
    }
    public String isValid(String password){
        Scanner scan = new Scanner(System.in);
        while(!validPassword)
        {
            System.out.println("Passwords must have at least 8 characters");
            System.out.println("Passwords must have at least one special character");
            System.out.println("Please enter your desired password:"); 
            
            password = scan.nextLine();
            int specialCharCount=0;
            //iterate over each character to see if it is a special character
            for(int i=0;i<password.length(); i++)
            {
                if(!(Character.isLetterOrDigit(password.charAt(i))))
                {
                    //now we know there is at least one special character
                    specialCharCount++;
                }
            }
            if(specialCharCount>0 &&password.length()>7)
            {
                validPassword=true;
            }
            //To add more rules, just add another if statement to this loop

        }//loop only ends when password is valid so now we create the User
            return password;

    }
    
}
