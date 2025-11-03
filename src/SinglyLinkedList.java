

/*
* Making generic in the earlier stage looks over engineering
* hence go for the specific object type. In this case it is HashNode contains (key and value)
*
* */
public class SinglyLinkedList<T> implements List<T>{

    private Node<T> first;
    private int size;

    public SinglyLinkedList(){
        first  = null;
        size = 0;
    }

    public int getSize(){
        return size;
    }

    @Override
    public Node<T> get(T data) {
        Node<T> currentNode = first;
        while(currentNode != null){
            if(currentNode.getData() == data){
                return currentNode;
            }
            currentNode = currentNode.getNext();
        }
        return null;
    }

    @Override
    public void addOrOverride(T data) { //currently it add first
        first = new Node<T>(data, first);
        size += 1;
    }

    @Override
    public void remove(T data) {
        Node<T> currentNode = first;
        Node<T> previousNode = first;

        while(currentNode != null){
            if(currentNode.getData() == data){
                if(currentNode == first){
                    first = currentNode.getNext();
                }
                else{
                    previousNode.setNext(currentNode.getNext());
                }
                currentNode.setNext(null);
                size -= 1;
                break;
            }
            previousNode = currentNode;
            currentNode = currentNode.getNext();
        }
    }
}
