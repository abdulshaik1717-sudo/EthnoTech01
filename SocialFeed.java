import java.util.*;
class Node {
    String post;
    Node prev,next;
    Node(String post) {
        this.post=post;
    }
}
public class SocialFeed {
    static Node head =null,current=null;
    static void insert(String p) {
        Node n=new Node(p);
        if (head==null)
            head=current=n;
        else {
            Node t=head;
            while(t.next != null)t =t.next;
            t.next=n;
            n.prev=t;
        }
    }
    static void sponsored(String p) {
        Node n=new Node("Sponsored:"+p);
        n.next=head;
        if(head!=null)head.prev=n;
        head=current=n;
    }
    static void next() {
        if(current!=null && current.next!=null)
            System.out.println("Next: "+(current=current.next).post);
    }
    static void prev() {
        if (current != null && current.prev != null)
            System.out.println("Previous: " + (current=current.prev).post);
    }
    static void delete() {
        if(current==null) return;
        if(current.prev!=null)
            current.prev.next=current.next;
        if (current.next!=null)
            current.next.prev=current.prev;
        if (current==head)
            head=current.next;
        current=head;
        System.out.println("Post Deleted");
    }
    static void display() {
        Node t=head;
        while(t!=null) {
            System.out.print(t.post+"<->");
            t=t.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        insert("Java Post");
        insert("Travel Post");
        sponsored("Buy Premium");
        display();
        next();
        next();
        prev();
        delete();
        display();
    }
}