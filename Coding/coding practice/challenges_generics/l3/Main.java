package challenges_generics.l3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;


record User(int id, String name) {
};

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(new User(45, "john"), new User(35, "sheamus"),
                new User(65, "drew"), new User(95, "seth"), new User(15, "roman"));

        Function<User, String> keyExtractor = (user) -> user.name();

        System.out.println(toMap(users, keyExtractor));
    }

    public static <T, K> Map<K, T> toMap(List<T> list, Function<T, K> keyExtractor) {
        Map<K, T> result = new HashMap<>();
        list.forEach(item -> result.put(keyExtractor.apply(item), item));

        return result;
    }
}
