package org.example;
import java.util.scanner;
public class palindrome {
    public static void main(Strings[] args){
        String str="madam";
        boolean isPalindrome=true;
        for(int i=0;i<str.len()/2;i++){
            if(str.charAT(i)!=charAt(str.len()-i-1)){
                isPalindrome=false;
                break;
            }
        }
        isPalindrome{
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}
