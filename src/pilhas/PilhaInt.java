package pilhas;

public class PilhaInt {
    final int N = 6;
    int dados[] = new int[N];
    int topo;

    public void init(){
        topo=0;
    }
    public boolean isEmpty(){
        return (topo==0);
    }

    public boolean isfull(){
        return (topo==N);
    }
    public void push(int elem){
        if (isfull()){
            System.out.println("Stack Overflow");
        }else {
        dados[topo] = elem;
        topo++;
        }
    }

    public int pop(){
        topo--;
        return dados[topo];
    }

    public void esvazia(){
        while (!isEmpty()){
            System.out.printf("\t"+pop());
        }
    }

    public int top(){
        return dados[topo-1];
    }
}
