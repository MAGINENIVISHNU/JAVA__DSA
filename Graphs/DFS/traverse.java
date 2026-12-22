package Graphs.DFS;
import java.util.*;
public class traverse {
    public static void dfs(int start,ArrayList<ArrayList<Integer>>adj,int V ){
        Stack<Integer>s=new Stack<>();
        boolean visited[]=new boolean[V];
        s.push(start);
        while(!s.isEmpty()){
            int cur=s.pop();
           if(!visited[cur]){
            visited[cur]=true;
            System.out.println(cur+" ");
            for(int i=0;i<adj.get(cur).size();i++){
                int neigh=adj.get(cur).get(i);
                if(!visited[neigh]){
                    s.push(neigh);
                }
            }
           }
        }
    }

    public static void main(String[] args) {

        int V = 5;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected graph
        adj.get(0).add(1);
        adj.get(0).add(2);

        adj.get(1).add(0);
        adj.get(1).add(3);
        adj.get(1).add(4);

        adj.get(2).add(0);
        adj.get(3).add(1);
        adj.get(4).add(1);

        dfs(0, adj, V);
    }
}


