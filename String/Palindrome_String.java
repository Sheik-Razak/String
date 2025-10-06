package String;

import java.util.Scanner;

public class Palindrome_String {
    static void palindrome(String str) {
        String reverse = "";
        for(int i=str.length()-1; i>=0; i--) {
            reverse+= str.charAt(i);
        }
        if(reverse.equals(str))
            System.out.println("The Given String is Palindrome");
        else
            System.out.println("The Given String is Not a Palindrome");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any String to check Palindrome: ");
        String input = sc.nextLine();
        palindrome(input);
    }
}
