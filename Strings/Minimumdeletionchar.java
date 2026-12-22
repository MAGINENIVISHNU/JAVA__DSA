import java.util.*;

public class Minimumdeletionchar {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int k=sc.nextInt();
        System.out.println(delete(s,k));
    }
    public static int delete(String s,int k){
        if(s.length()==0){
            return 0;
        }
        HashMap<Character,Integer>set=new HashMap<>();
        for(int i=0;i<s.length();i++){
           set.put(s.charAt(i), set.getOrDefault(s.charAt(i), 0) + 1);
        }
       ArrayList<Integer>l=new ArrayList<>(set.values());
       Collections.sort(l);
       int delete=0;
       int remove=set.size()-k;
       for(int i=0;i<remove;i++){
        delete+=l.get(i);
       }
       return delete;
        
    }
}
