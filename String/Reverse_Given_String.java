package String;

import java.util.Scanner;

public class Reverse_Given_String {

    //Logic method to reverse the string
    static String reverse(String str) {
        String reverse = "";
        for(int i = str.length()-1; i >= 0; i--){
            reverse+= str.charAt(i);
        }
        return reverse;
    }

    //main body
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Anything to reverse: ");
        String str = sc.nextLine();
        System.out.println("The reversed String is : "+reverse(str));//calling method
    }
}
