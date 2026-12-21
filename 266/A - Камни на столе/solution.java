import java.util.Scanner;
 
public class Stones_on_the_Table {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        String stone = input.next();
        int counter = 0;
        for (int i = 0; i < n - 1; i++){
            if (stone.charAt(i) == stone.charAt(i + 1 )){
                counter++;
            }
        }
 
        System.out.println(counter);
        input.close();
    }
}