// Frequency of the array and sub problems
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    int arr[]={1,2,1,3,2,2};
    int max=0,n=0;
    for(;n<arr.length;n++)
        if(max<arr[n])
            max=arr[n];
    int c[]=new int[max+1];

    for(int i=0;i<arr.length;i++){
        c[arr[i]]++;
    }
    for (int i=0;i<c.length;i++) {
        // for unique elem
        if(c[i]==1)
            System.out.println("unique elem of array // without duplicates "+i);
        //duplicate elem of the array
        if(c[i]>1)
        System.out.println("duplicate elements of array "+i);
    }
    //maximum elm
    System.out.println("maximum elm "+(c.length-1));
    //second maximum elm
    System.out.println("second maximum elm "+(c.length-2));
    
    System.out.println("ascend array sorting");
    //sorting ascending 
    for(int i=0;i<c.length;i++){
        if(c[i]>0){
            System.err.println(i);
        }
    }
    System.out.println("descend array sorting");
     for(int i=c.length-1;i>0;i--){
        if(c[i]>0){
            System.err.println(i);
        }
    }
     System.out.println("array sorting with all elem");
     for(int i=0;i<c.length;i++){
         if(c[i]>0){
        for(int j=0;j<c[i];j++){
            System.err.println(i);
        }
    }
    }
    System.out.println("array sorting based on occurrence ");
     for(int i=0;i<c.length;i++){
         if(c[i]>0){
        for(int j=0;j<c[i];j++){
            System.err.println(i);
        }
    }
    }
    }
}
