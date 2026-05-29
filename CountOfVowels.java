
import java.util.*;
class CountOfVowels{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER YOR STRING :");
        String name=sc.next();;
        int count=0;
        for(int i=0;i<name.length();i++){
            char ch=Character.toLowerCase(name.charAt(i));
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count++;
            }
        }
        System.out.println("count of vowels is :"+count);
        sc.close();
    }
}