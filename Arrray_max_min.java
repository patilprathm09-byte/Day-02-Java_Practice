import java.util.*;
public class Arrray_max_min {
    public static void main(String args[]){
        int i,max,min;
        int arr[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 5 Array elemts:");
        for(i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }   
        max=arr[0];
        min=arr[0];
        for(i=0;i<5;i++){
          if(arr[i]>max)
          {
            max=arr[i];
          }
          else if(arr[i]<min){
            min=arr[i];
          }
        }
        System.out.println("Max in Array:"+max);
        System.out.println("Min in Array:"+min);
    }
}
