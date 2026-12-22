package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class luckyornot {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        ArrayList<Integer>a=new ArrayList<>();
        int m=1;
        for(int i=0;i<n;i++){
            a.add(m++);
        }
        int i=0;
        for(int j=0;j<a.size();j++){
            System.out.print(a.get(j));
        }
        System.out.println();
        while(a.size()!=1){
            i=1%a.size();
            System.out.print(i+" ");
            a.remove(i);
        }
        System.out.println();
       System.out.println(a.get(0));
        
    }
}
