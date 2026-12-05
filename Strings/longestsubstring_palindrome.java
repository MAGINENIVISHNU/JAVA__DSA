import java.util.Scanner;

public class longestsubstring_palindrome {
     public static void main(String [] args){
       Scanner sc=new Scanner(System.in);
       String s=sc.next();
       System.out.println(paliadrome(s));
    }
    public static String paliadrome(String s){
        int n=s.length();
       // System.out.println("Length "+n);
        if(n==0){
            return "";
        }
    int st=0;
    int max=1;
    for(int k=0;k<n;k++){
        int i=k;
        int j=k;
        while(i>=0 && j<n && (s.charAt(i)==s.charAt(j))){
            if(j-i+1>max){
                max=j-i+1;
                st=i;
            }
            i--;
            j++;
        }
        i=k;
        j=k+1;
        while(i>=0 && j<n && (s.charAt(i)==s.charAt(j))){
            if(j-i+1>max){
                max=j-i+1;
                st=i;
            }
            i--;
            j++;
        }
    }
    return s.substring(st,st+max);
    }
}
