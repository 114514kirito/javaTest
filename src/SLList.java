public class SLList {
    private static class IntNode {
        public int items;
        public IntNode next;
        IntNode(int i, IntNode r){
            items=i;
            next=r;
        }
    }
    private IntNode sentinel;
    private int size;
    public SLList(int x){
        sentinel =new IntNode(0,null);
        IntNode first=new IntNode(x,null);
        sentinel.next=first;
        size=1;
    }
    public SLList(){
        sentinel=new IntNode(0,null);
        size=0;
    }
    public int size(){
        return size;
    }
    public void addFirst(int x){
        sentinel.next=new IntNode(x,sentinel.next);
        size +=1;
    }
    public void addLast(int x){
        size +=1;
        IntNode P=sentinel;
        while (P.next !=null){
            P= P.next;
        }
        P.next=new IntNode(x,null);
    }
    private int getitem(IntNode P,int i){

        if (i==0){
            return P.items;
        }
        return getitem(P.next,i-1);
    }
    public int getitem(int i){
        return getitem(sentinel.next,i);
    }
    public int getFirst(){
        return sentinel.next.items;
    }

    public static void main(String[] args) {
        SLList P=new SLList(5);
        SLList q=new SLList();
        P.addFirst(1);
        for (int i=0;i<5;i++){
            P.addLast((i+2)*5);
        }
        System.out.println(P.size());
        System.out.println(P.getitem(5));
        System.out.println(P.getFirst());

    }
}
