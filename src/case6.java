import java.util.Scanner;

public class case6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the word: ");
        String word = sc.nextLine().toLowerCase();

        String reverse = new StringBuilder(word).reverse().toString();
        if (word.equals(reverse)) {
            System.out.println(word + " is a palindrome");
        }else{
            System.out.println(word +" is not a palindrome ");
            sc.close();
        }
    }
}
