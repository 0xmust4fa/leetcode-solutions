import java.util.Scanner;
 
public class Next_Round {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int k = input.nextInt();
        int[] scores = new int[n];
 
        for (int i = 0; i < n; i++){
            scores[i] = input.nextInt();
        }
 
        int counter = 0;
        int cutoff = scores[k - 1];
        for (int i = 0; i < n; i++) {
            if (scores[i] >= cutoff && scores[i] > 0) {
                counter++;
            }
        }
        System.out.println(counter);
        input.close();
    }
}