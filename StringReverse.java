import java.util.*;
class StringReverse{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE STRING :");
        String word=sc.next();
        String reverse="";
for(int i=word.length()-1;i>=0;i--){
    reverse=reverse+word.charAt(i);
}
System.out.println("REVERSED STRING IS :"+reverse);
sc.close();
    }
}