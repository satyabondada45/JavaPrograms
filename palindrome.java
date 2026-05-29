import java.util.*;
class palindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE STRING :");
        String word=sc.next();
        String reverse="";
        for(int i=word.length()-1;i>=0;i--){
            reverse=reverse+word.charAt(i);
        }
        if(word.equalsIgnoreCase(reverse)){
            System.out.println("PALINDROME");
        }
        else{
            System.out.println("NOT A PALINDROME");
        }
        sc.close();
    }
}