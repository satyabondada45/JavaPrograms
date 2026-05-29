import java.util.Arrays;
class arraypalidrome {
    public static void main(String[] args){
        int[] a={1,2,3,2,1};
        System.out.println(Arrays.toString(a));
        int start=0;
        int end=a.length-1;
        String palindrome="";
        while(start<end){
            if(a[start]!=a[end]){
                palindrome="NOT A PALINDROME";
                break;
            }
            else{
                palindrome="A PALINDROME";
            }
           start++;
           end--;
        }
         System.out.println(palindrome);
    }
}