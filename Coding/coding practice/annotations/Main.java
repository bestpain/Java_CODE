package annotations;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {
        MyService service = new MyService("VLC");
        System.out.println(MyService.class.getAnnotations().length);
        for (Method method : MyService.class.getDeclaredMethods()) {
            if (method.isAnnotationPresent(LogExecutionTime.class)) {
                long start = System.currentTimeMillis();

                // invoke the method dynamically
                method.invoke(service);

                long end = System.currentTimeMillis();
                System.out.println("Method " + method.getName() + " executed in " + (end - start) + " ms");
            }
        }
    }
}
