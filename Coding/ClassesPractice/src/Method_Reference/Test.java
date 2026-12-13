package Method_Reference;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

class PlainOld{
    private int id;
    private static int idGenerator = 1;

    PlainOld(){
        id= idGenerator++;
        System.out.println("plain old Object created with id: %d".formatted(id));
    }

    public int getId(){
        return id;
    }

}

public class Test {
    public static void main(String[] args) {
        calculator(Integer::sum, 2, 3);
        calculator(Double::sum, 5.0,2.0);

        Supplier<PlainOld> reference = ()->new PlainOld();
        Supplier<PlainOld> reference1 = PlainOld::new; //creating method reference
        PlainOld newPoJo = reference1.get();

        Comparator<String> c1 = (s, anotherString) -> 12;
        int result = c1.compare("Bane","Dick");
        System.out.println(result);

        //passing lambda expn as method reference
        PlainOld[] oldObjects = plainOldObjects(()-> new PlainOld(),10);
        PlainOld[] oldObjects2 = plainOldObjects(PlainOld::new,10);
//        System.out.println(Arrays.toString(oldObjects));

        System.out.println("---------");

        calculator((s1,s2)->s1.concat(s2),"Hello","World");
        calculator(String::concat,"Hello","World");

        BinaryOperator<String> b1 = String::concat;
        BiFunction<String,String,String> b2 = (s1,s2) -> s1.concat(s2);
        UnaryOperator<String> u1 = (s1) -> s1.toUpperCase();

        System.out.println("---------");
        System.out.println(b1.apply("Hello","World"));
        System.out.println(b2.apply("Hello","World"));
        System.out.println(u1.apply("Hello"));

        System.out.println("---------");
        String result1 = "Hello".transform(u1);
        System.out.println(result1);
    }

    private static <T> void calculator(BinaryOperator<T> function, T val1, T val2) {
        T result = function.apply(val1, val2);
        System.out.println(result);
    }

    private static PlainOld[] plainOldObjects(Supplier<PlainOld> reference, int count){
        PlainOld[] oldObjects = new PlainOld[count];
//        for(int i=0;i<count;i++){
//            oldObjects[i] = reference.get();
//        }
        Arrays.setAll(oldObjects, i -> reference.get());
        return oldObjects;
    }
}
