import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class permutation {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.deepToString(permution(arr)));
    }
    public static Object[] permution(int [] arr){
        ArrayList<ArrayList<Integer>> v=new ArrayList<>();
        per(arr,v,new ArrayList<>(),new boolean[arr.length]);
        return v.toArray();
    }
    public static void per(int[] arr,ArrayList<ArrayList<Integer>> v
        ,ArrayList<Integer> v2,boolean arr2[]){
        if(v2.size()==arr.length){
            v.add(new ArrayList<>(v2));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(arr2[i]){
                
                continue;
            }
           
            v2.add(arr[i]);
            arr2[i]=true;
            per(arr, v, v2, arr2);
            
            v2.remove(v2.size()-1);
            arr2[i]=false;
            
        }
    
    }
}
