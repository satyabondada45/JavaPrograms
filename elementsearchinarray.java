import java.util.Arrays;
class elementssearchinarray{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,8};
        System.out.println(Arrays.toString(arr));
        boolean found =false;
        int a=9;
        for(int i=0;i<arr.length;i++){
            if(a==arr[i]){
                System.out.println("match found at :"+i);
                found=true;
                break;
            }
            }
            if(found==false){
                System.out.println("element not found");
    }
}}