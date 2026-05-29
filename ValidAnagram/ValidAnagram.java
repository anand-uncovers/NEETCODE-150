package ValidAnagram;

import java.util.Scanner;

public class ValidAnagram {

    public boolean isAnagram(String s, String t){

        if(s.length()!=t.length())return  false;

        int []charac = new int[26];

        for(int i=0;i<s.length();i++){
            charac[s.charAt(i) - 'a']++;
        }

        for(int i=0;i<t.length();i++){
            charac[s.charAt(i) - 'a']--;
        }

        for(int i:charac){
            if(i!=0)return false;
        }

        return true;
    }

    public static void main(String[]args){
        ValidAnagram va = new ValidAnagram();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string s: ");
        String s = sc.next();
        System.out.println("Enter the string t :");
        String t = sc.next();

        System.out.println("It is "+ va.isAnagram(s,t)+ "  that the given strings are valid anagrams.");

    }
}
