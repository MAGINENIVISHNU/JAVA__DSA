package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class subset {
    public static void main(String [] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println(subset(arr));
   }
   public static ArrayList<ArrayList<Integer>> subset(int [] arr){
    ArrayList<ArrayList<Integer>>v=new ArrayList<>();
    set(arr,v,0,new ArrayList<>());
    return v;    
   }
   private static void set(int [] arr,ArrayList<ArrayList<Integer>>v,int idx,ArrayList<Integer> current){
    if(idx==arr.length){
        v.add(new ArrayList<>(current));
        return;
    }
    current.add(arr[idx]);
    set(arr, v, idx+1, current);
    current.remove(current.size()-1);
    set(arr, v, idx+1, current);
   }
}
