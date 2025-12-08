public class DLList<T> {
    private  class Node{
        Node prev;
        T items;
        Node next;
        Node(Node prev,T items,Node next){
            this.prev=prev;
            this.items=items;
            this.next=next;
        }
    }
    private Node sentinel;
    private int size;
    public DLList(T i){
        sentinel=new Node(null,null,null);
        Node first =new Node(sentinel,i,sentinel);
        sentinel.prev=first;
        sentinel.next=first;
        size = 1;
    }
    public DLList(){
        sentinel=new Node(null,null,null);
        sentinel.next=sentinel;
        sentinel.prev=sentinel;
        size=0;
    }
    public void addFirst(T i){
        size+=1;
        Node first=new Node(sentinel,i,sentinel.next);
        sentinel.next.prev=first;
        sentinel.next=first;
    }
    public void addLast(T i){
        size+=1;
        Node last=new Node(sentinel.prev,i,sentinel);
        sentinel.prev.next=last;
        sentinel.prev=last;
    }
    public int size(){
        return size;
    }
    public T getFirst(){
        return sentinel.next.items;
    }
    public void removeLast(){
        if(size==0) return;
        Node last=sentinel.prev;
        last.prev.next=sentinel;
        sentinel.prev=last.prev;
        size--;

    }
    public static void main(String[] args) {
        DLList<Integer> L=new DLList<>(3);
        System.out.println(L.size());
        L.addLast(2);
        L.addLast(1);
        L.addLast(0);
        L.addFirst(4);
        System.out.println(L.size());

    }
}
