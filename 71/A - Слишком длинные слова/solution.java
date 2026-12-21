import java.util.Scanner;
 
public class Way_Too_Long_Words {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int T = input.nextInt();
        while (T-- > 0) {
            String n = input.next();
            System.out.println(n.length() <= 10 ? n : n.charAt(0) + "" + (n.length()-2) + "" + n.charAt(n.length()-1));
        }
        input.close();
    }
}