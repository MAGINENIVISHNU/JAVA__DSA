 import java.util.*;
public class whateven {
   
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int arr[]=new int[s.length()];
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i)-'0';
        }
        int arr2[]=new int[s.length()];
        for(int i=0;i<s.length();i++){
            int cnt=0;
            for(int j=i;j<s.length();j++){
                if((1&arr[j])==0 && arr[j]!=0){
                    cnt++;
                }
            }
            arr2[i]=cnt;
        }
        for(int i:arr2){
            System.out.print(i+" ");
        }
    }
}

