import java.util.Scanner;
 
public class Boy_or_Girl {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String a = input.next();
        String uni = "";
 
        for (int i = 0; i < a.length(); i++){
            char c = a.charAt(i);
            if (uni.indexOf(c) == -1){
                uni+=c;
            }
        }
 
        System.out.println(uni.length()%2==0 ? "CHAT WITH HER!":"IGNORE HIM!");
 
        input.close();
    }
}