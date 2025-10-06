package String;

import java.util.Scanner;

public class Count_Vowels_and_Consonants {
    static void logic(String str) {
        int count=0;

        String str1 = str.toLowerCase();

        for(int i=0; i<str.length(); i++){
            if(str1.charAt(i)=='a'|| str1.charAt(i)=='e'||str1.charAt(i)=='i'||str1.charAt(i)=='o'||str1.charAt(i)=='u'){
                count++;
            }
        }

        System.out.println("Number of Vowels in a given string are "+count);
        System.out.println("Number of Consonants in a given string are "+(str.length()-count));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any String : ");
        String str = sc.nextLine();
        logic(str);
    }
}
