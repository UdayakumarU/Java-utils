public interface List<T> {
    public T get(T item);
    public void addOrOverride(T item);
    public void remove(T item);
}
