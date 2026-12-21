import java.util.Arrays;
import java.util.Scanner;
 
public class Helpful_Maths {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String a = input.next();
        String[] nums = a.split("\\+");
 
        Arrays.sort(nums);
        String result = String.join("+", nums);
        System.out.println(result);
 
        input.close();
    }
}