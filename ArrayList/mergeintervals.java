package ArrayList;
import java.util.*;
public class mergeintervals {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int interval[][]=new int[n][2];
        for(int i=0;i<n;i++){
            interval[i][0]=sc.nextInt();
            interval[i][1]=sc.nextInt();
        }
        System.out.println(Arrays.deepToString(merge(interval)));
    }
    public static int[][] merge(int [][]interval){
        if(interval.length==0){
            return new int[0][2];
        }
        ArrayList<int[]>ans=new ArrayList<>();
        Arrays.sort(interval,(a,b) -> Integer.compare(a[0], b[0]));
        int st=interval[0][0];
        int end=interval[0][1];
        for(int i=1;i<interval.length;i++){
            if(interval[i][0]<=end){
                end=Math.max(interval[i][1],end);
            }else{
                ans.add(new int[]{st,end});
                st=interval[i][0];
                end=interval[i][1];
            }
        }
        ans.add(new int[]{st,end});
        return ans.toArray(new int[ans.size()][]);
    }
}
