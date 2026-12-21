import java.util.Scanner;
 
public class Bear_and_Big_Brother {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int years = 0;
 
        for (; a <= b;){
            a *= 3;
            b *= 2;
            years++;
        }
 
        System.out.println(years);
        input.close();
    }
}