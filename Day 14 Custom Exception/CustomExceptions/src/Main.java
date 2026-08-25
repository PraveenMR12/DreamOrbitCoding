import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Voter ID App");
        System.out.println("Enter Age");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try{
            ageChecker(age);
        }catch (YoungerAgeException ye){
            System.out.println(ye.getMessage());
        }
    }

    public static void ageChecker(int age) throws YoungerAgeException {
        if (age < 18) {
            throw new YoungerAgeException("You are Younger come back when you became 18");
        }else{
            System.out.println("Voter ID created");
        }
    }
}
