import java.util.*;
public class fixedpoint {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Binary(arr));
    }
    public static int Binary(int [] arr){
        if(arr.length==0){
            return -1;
        }
        int ans=-1;
        int l=0,h=arr.length-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(arr[mid]==mid){
                ans=mid;
                h=mid-1;
            }
            else if(arr[mid]<mid){
                l=mid+1;
            }else{
                h=mid-1;
            }
        }
        return ans;
    }
}
