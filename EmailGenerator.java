import java.util.Scanner;
public class EmailGenerator{
    public static void main(String[] arg){
        //Declare variables and objects
        Scanner sc = new Scanner(System.in);
        // class object
        System.out.print("Enter first name");
        String fname = sc .nextLine();
        System.out.print("Enter Second name");
        String lname = sc .nextLine();
        String email = fname + "." + lname + "@nit.edu.pk";
        email = email.toLowerCase();
        System.out.println("Email in lower case: " +email);
        sc.close();
    }
}