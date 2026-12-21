import java.util.Scanner;
 
public class Petya_and_Strings {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String a = input.next();
        String b = input.next();
        int result = a.compareToIgnoreCase(b);
        System.out.println(result < 0 ? "-1" : (result > 0 ? "1" : "0"));
        input.close();
    }
}