package Arrays;

import java.util.Scanner;

public class Max_avg_subarray {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target");
        int k=sc.nextInt();
        System.out.print(index(arr,k));
   }
   public static double index(int [] arr,int k){
    int cur=0;  
    for(int i=0;i<k;i++){
        cur+=arr[i];
    }
    int max=cur;
    for(int i=k;i<arr.length;i++){
        cur=cur-arr[i-k]+arr[i];
        max=Math.max(max, cur);
    }
    return (double) max/k;    
   }
}
