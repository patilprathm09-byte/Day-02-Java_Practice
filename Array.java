import java.util.Scanner;

public class Array {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int i,sum=0,avg;
        int arr[]=new int[5];
        System.out.println("Enter 5 of array:");
        for(i=0;i<5;i++){
            arr[i]=sc.nextInt();
            sum +=arr[i];
        }
        avg=sum/5;
        System.out.println("Sum of array:"+sum);
        System.out.println("Avg of array:"+avg);
    }
}
