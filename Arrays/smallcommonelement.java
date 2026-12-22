package Arrays;
import java.util.*;
public class smallcommonelement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int arr[][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println(small(arr));
    }
    public static int small(int [][] arr){
        if(arr.length==1){
            return arr[0][0];
        }
        for(int i=0;i<arr[0].length;i++){
            int cnt=1;
            for(int j=1;j<arr.length;j++){
                if(binary(arr[j],0,arr[j].length-1,arr[0][i])){
                    cnt++;
                }else{
                    break;
                }
            }if(cnt==arr.length){
                return arr[0][i];
            }
        }
        return -1;
    }
    public static boolean binary(int [] arr,int l,int h,int target){
        while(l<=h){
            int mid=l+(h-l)/2;
            if(arr[mid]==target){
                return true;
            }else if(arr[mid]<target){
                l=mid+1;
            }else{
                h=mid-1;
            }
        }
        return false;
    }
}
