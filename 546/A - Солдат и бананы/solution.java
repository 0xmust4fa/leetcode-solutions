import java.util.Scanner;
 
public class Soldier_and_Bananas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int k = input.nextInt();
        int n = input.nextInt();
        int w = input.nextInt();
 
        int count = 0;
        for (int i = 1; i <= w; i++) count += k * i;
        System.out.println(count > n ? count - n : 0);
        input.close();
    }
}