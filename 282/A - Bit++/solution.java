import java.util.Scanner;
 
public class Bit_plus_plus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int T = input.nextInt();
        int x = 0;
        while (T-- > 0) {
            String n = input.next();
            if (n.charAt(1) == '+') x++;
            else x--;
        }
        System.out.println(x);
        input.close();
    }
}