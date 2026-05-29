import java.util.*;
class NumberOfCharacters{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE STRING :");
        String word=sc.next();
        System.out.println("number of characters are :"+word.length());
        sc.close();
    }
}
