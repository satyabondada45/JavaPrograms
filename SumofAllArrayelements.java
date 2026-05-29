

class SumofAllArrayelements{
    public static int sumarray(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        return sum;
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,7,8};
         int result=sumarray(arr);
        System.out.println("SUM OF ARRAY ELEMENTS IS :"+result);
    }
}