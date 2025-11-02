import java.util.*;
import java.util.Scanner;

public class case7 {
    public static void main(String[] args) {
        ArrayList<String> usernames = new ArrayList<>(Arrays.asList("bibil","ayel","felix","mingyu","xavier","soobin"));
        ArrayList<String> password = new ArrayList<> (Arrays.asList("567","posaidon","piyik","467","lumiere","soaayy")); 
    
        Scanner sc = new Scanner ( System.in);
        System.out.print("Enter the username: ");
        String user = sc.nextLine();
        System.out.print("Enter the passwors: ");
        String pass = sc.nextLine();

        boolean valid = false ;
        for (int i = 0; i <usernames.size(); i ++) {
            if (usernames.get(i).equals(user) && password.get(i).equals (pass)) {
                valid = true;
                break;
            }
        }
        if (valid) {
            System.out.println("Username and password valid, you can login into the dashboard");
        }else{
            System.out.println("wrong username and password");

            sc.close();
        }
    }
}
