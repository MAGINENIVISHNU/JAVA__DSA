import java.util.PriorityQueue;
import java.util.Scanner;

public class ksmallest {
     public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        PriorityQueue<Integer>q=new PriorityQueue<>();
        for(int i=0;i<n;i++){
            q.add(arr[i]);
        }
        int m=sc.nextInt();
        while(m!=0){
            System.out.print(q.poll()+" ");
            m--;
        }
    }
}
