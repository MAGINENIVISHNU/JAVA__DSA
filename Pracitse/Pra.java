import java.util.*;
class Pra{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[][]=new int[n][2];
        for(int i=0;i<n;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i][0]+" "+arr[i][1]+"   ");
        }

        System.out.println();
          Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        int ans[][]=new int[n][2];
        ans[0][0]=arr[0][0];
        int st=arr[0][0];
        int end=arr[0][1];
        for(int i=1;i<n;i++){
           if(arr[i][1]>end){
            ans[i][0]=st;
            ans[i][1]=end;
            st=arr[i][0];
            end=arr[i][1];
           }else{
            st=Math.min(st, arr[i][0]);
            end=Math.max(end, arr[i][1]);
           }
        }
        ans[n-1][0]=st;
        ans[n-1][1]=end;
        for(int i=0;i<n;i++){
            System.out.print(ans[i][0]+" "+ans[i][1]+"  ");
        }

    }
}