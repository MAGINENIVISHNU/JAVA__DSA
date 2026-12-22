import java.util.*;
class koko{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int hour=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
       // System.out.println();
        System.out.println(min(arr,hour));
    }
    public static int min(int[] arr,int hour){
        int l=1;
        int h=0;
        for(int i=0;i<arr.length;i++){
            h=Math.max(h,arr[i]);
        }
        while(l<h){
            int sum=0;
            int mid=l+(h-l)/2;
            for(int i=0;i<arr.length;i++){
                sum+=(arr[i]+(mid-1))/mid;
            }
            if(sum<=hour){
                h=mid;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}