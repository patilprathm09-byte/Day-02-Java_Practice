import java.util.*;
public class StringManipulation {
    public static void main(String args[]){
        String str,strn="World";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String :");
        str=sc.next();
        System.out.println("String:"+str);
        System.out.println("Length:"+str.length());
        System.out.println("Replace:"+str.replace("o","O"));
        System.out.println("Upper case:"+str.toUpperCase());
        System.out.println("Lower case:"+str.toLowerCase());
        String unitcase;
        unitcase=str.substring(0,1).toUpperCase()+str.substring(1).toLowerCase();
        System.out.println("UnitCase:"+unitcase);
    }
    
}
