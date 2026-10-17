import java.util.*;
public class Implementation {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Enter the values");
        ll v=new ll();
        for(int i=0;i<n;i++){
            v.add(sc.nextInt());
        }
        v.print();

    }
}
class ll{
    Node head;
    class Node{
        int v;
        Node next;
        Node(int v, Node next){
            this.v=v;
            this.next=null;
        }
    }
    public void add(int v){
        Node nw=new Node(v,null);
        if(head==null){
            head=nw;
            return;
        }
        Node cur=head;
        while(cur.next!=null){
            cur=cur.next;
        }
        cur.next=nw;
    }
    public void print(){
        if(head==null){
            System.out.println("Empty");
            return;
        }
        Node cur=head;
        while(cur!=null){
            System.out.print(cur.v+"-->");
            cur=cur.next;
        }
        System.out.println("Null");
    }
}
