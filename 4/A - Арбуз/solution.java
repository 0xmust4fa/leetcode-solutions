import java.util.Scanner;
 
public class Watermelon_codeforces {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int X = input.nextInt();
        System.out.println((X % 2 == 0 && X > 2) ? "YES" : "NO");
    }
}