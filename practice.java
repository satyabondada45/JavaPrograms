import java.util.Scanner;

class practice{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);

//INTIALIAZING SIZE OF THE ARRAY
int x,sum=0,a,b;
System.out.print("ENTER THE SIZE OF ARRAY :");
x=sc.nextInt();
int[] arr=new int[x];

//ENTERING ARRAY ELEMENTS
System.out.println("===================ENTER THE ELEMENTS OF THE ARRAY ==========================");
for(int i=0;i<arr.length;i++){
System.out.print("ENTER THE ELEMENT "+(i+1)+" :");
arr[i]=sc.nextInt();
}
System.out.println("==============ARRAY ELEMENTS ARE===============");
for(int j=0;j<arr.length;j++){
System.out.println("ELEMENT "+j+":"+"["+arr[j]+"]");
}	
System.out.print("SIZE OF ARRAY IS "+x);
System.out.print("ENTER THE ARRAY INDEX WITHIN RANGE OF "+x+" :");
a=sc.nextInt();
System.out.print("ENTER THE ARRAY INDEX WITHIN RANGE OF "+x+" :");
b=sc.nextInt();
sum=arr[a]+arr[b];
System.out.print("SUM OF THE GIVEN ARRAY INDEXE VALUES  ARE :"+sum);
}
}