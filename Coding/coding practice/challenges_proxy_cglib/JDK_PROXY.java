package challenges_proxy_cglib;

import java.lang.reflect.Proxy;

interface PaymentService {
    void pay();
}

class PaymentServiceImpl implements  PaymentService{
    @Override
    public void pay() {
        System.out.println("Real payment executed");
    }
}

public class JDK_PROXY {

    public static void main(String[] args) {
        PaymentService target = new PaymentServiceImpl();

        PaymentService proxy = (PaymentService) Proxy.newProxyInstance(
                PaymentService.class.getClassLoader(),
                new Class<?>[]{PaymentService.class},
                (proxyObject, method, arguments) -> {
                    System.out.println("before method");

                    Object result = method.invoke(target, arguments);

                    System.out.println("After method");

                    return result;
                }
        );

        proxy.pay();
        System.out.println(proxy.getClass().getName());
    }
}
