import java.util.Scanner;
 
public class Word {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.next();
        int upper = 0;
        int lower = 0;
        for (int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if (Character.isUpperCase(c)) upper++;
            else lower++;
        }
        System.out.println(upper > lower ? s.toUpperCase() : s.toLowerCase());
 
        input.close();
    }
}