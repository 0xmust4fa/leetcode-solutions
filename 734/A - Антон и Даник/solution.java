import java.util.Scanner;
public class Anton_and_Danik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        String s = input.next();
        int countA = 0;
        for (int i = 0; i < n; i++) if (s.charAt(i) == 'A') countA++;
        System.out.println(countA > n - countA ? "Anton" : (countA == n - countA ? "Friendship" : "Danik"));
        input.close();
    }
}