package challenges_functionalInterface;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@FunctionalInterface
public interface Operate<T> {
    T operate(T a, T b);
}
