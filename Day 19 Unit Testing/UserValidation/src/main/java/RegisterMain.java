import com.dreamorbit.userdetails.InvalidException;
import com.dreamorbit.userdetails.UserDetails;

import java.util.Scanner;

public class RegisterMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDetails userDetails = new UserDetails();
        boolean operation = true;
        while (operation){
            System.out.println("1. Set First Name for the user\n" +
                    "2. Set Last Name for the user\n" +
                    "3. Set Phone Number for the user\n" +
                    "4. Set Password for the user\n" +
                    "5. Set the Email ID for the user\n" +
                    "6. Get user details\n" +
                    "7. Exit");
            int option = sc.nextInt();


            switch(option){
                case 1:
                    userDetails.setFirstName();
                    break;
                case 2:
                    userDetails.setLastName();
                    break;
                case 3:
                    userDetails.setPhoneNumber();
                    break;
                case 4:
                    userDetails.setPassword();
                    break;
                case 5:
                    userDetails.setEmailID();
                    break;
                case 6:
                    System.out.println(userDetails);
                case 7:
                    operation=false;
                    break;
                default:
                    System.out.println("Invalid option");
            }

        }
    }
}
