import java.util.Scanner;

public class case4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("input: ");
        String nama = sc.nextLine();

        for (int i =1; i <= nama.length(); i++) {
            System.out.println(nama.substring(0,i).toUpperCase());
        }
    sc.close();
    }
}
