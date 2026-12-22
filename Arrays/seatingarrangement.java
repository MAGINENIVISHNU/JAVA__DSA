import java.util.*;
class seatingarrangement{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        int s=sc.nextInt();
        if(n==0){
            System.out.println(false);
            return;
        }
        if(n==1){
            if(arr[0]==0 && s==1){
                System.out.println(true);
                return;
            }else{
                System.out.println(false);
                return;
            }
        }
        int cnt=0;
        int i=0;
        int j=i+1;
       while(i<n && j<n){
           if(arr[i]==0 && arr[j]==0){
               cnt++;
           }
           i++;
           j++;
       }
       if((cnt-1)==s){
           System.out.println(true);
       }else{
           System.out.println(false);
       }
    }
}
