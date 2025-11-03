public class Node<T> {
    private T data;
    private Node<T> next;

    public Node(T data, Node<T> next){
        this.data = data;
        this.next = next;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
       return this.data;
    }

    public Node<T> getNext(){
        return this.next;
    }

    public void setNext(Node<T> node){
        this.next = node;
    }

    public boolean equals(Node<T> other){
        if(this == other)
            return true;
        if(this.data == null)
            return other.data == null;
        return this.data.equals(other.data);
    }
}