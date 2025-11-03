/**
 * Instead of going with generic type lets go more specific as HashNode
 * Move to generic based on how things are going
 */
public interface List<T> {
    public Node<T> get(T item);
    public void addOrOverride(T item);
    public void remove(T item);
}
