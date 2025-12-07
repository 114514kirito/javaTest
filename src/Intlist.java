public class Intlist {
    public int first;
    public Intlist rest;

    public Intlist(int f, Intlist r) {
        first = f;
        rest = r;
    }

    /* Return size of the list using ...recursion */
    public int size() {
        if (rest == null) {
            return 1;
        }
        return 1 + rest.size();
    }

    /*Return size of the list not using ... recursion*/
    public int iterativeSize() {
        Intlist l = this;
        int size = 0;
        while (l != null) {
            size++;
            l = l.rest;
        }
        return size;
    }

    public int get_i(int i) {
        if (i == 0) {
            return first;
        }
        return rest.get_i(i - 1);
    }

    public int iterative_get_i(int i) {
        Intlist L = this;
        int count = 0;
        while (count != i) {
            L = L.rest;
            count += 1;
        }
        return L.first;
    }


    public static void main(String[] args) {
        Intlist L = new Intlist(15, null);
        L = new Intlist(10, L);
        L = new Intlist(5, L);
        L=new Intlist(20,L);
        L=new Intlist(30,L);
        L=new Intlist(40,L);
        System.out.println(L.size());
        System.out.println(L.get_i(5));


    }
}
