import java.util.*;
class cntcommon{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        String s2=sc.next();
       HashSet<Character>s=new HashSet<>();
        for(int i=0;i<s1.length();i++){
            s.add(s1.charAt(i));
        }
        int cnt=0;
        for(int i=0;i<s2.length();i++){
            if(s.contains(s2.charAt(i))){
                cnt++;
                s.remove(s2.charAt(i));
            }
        }
        System.out.println(cnt);
    }
}