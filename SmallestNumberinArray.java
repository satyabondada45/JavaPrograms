
class smallestnumberinarray{
    public static int findmin(int[] arr){
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args){
        int[] arr={5,2,8,1,9};
        int result=findmin(arr);
        System.out.println("smallest number in the arrays is :"+result);
    }
}