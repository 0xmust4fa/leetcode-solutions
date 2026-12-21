import java.util.Scanner;
 
public class Team {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int T = input.nextInt();
        int counter = 0;
        while (T-- > 0) {
            int p = input.nextInt();
            int v = input.nextInt();
            int t = input.nextInt();
            if (p+v+t >= 2) counter++;
        }
        System.out.println(counter);
        input.close();
    }
}