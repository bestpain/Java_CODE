package challenges_methodreference;

@FunctionalInterface
public interface Calculate<T>{
    public T operate(T a, T b);

}
