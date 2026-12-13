package challenges_reflection;


import java.lang.reflect.*;

public class Reflection {

    public static void main(String[] args) throws InstantiationException, IllegalAccessException,
            ClassNotFoundException, NoSuchMethodException, InvocationTargetException, NoSuchFieldException {
        //getting the "class" object for reflection
        Class vehicleClassOne = Vehicle.class;
        Class vehicleClassTwo = Class.forName("challenges_reflection.Vehicle");


        System.out.println(vehicleClassOne.getName());
        System.out.println((Modifier.toString(vehicleClassOne.getModifiers())));

//        Method[] vehicleMethods = vehicleClassOne.getDeclaredMethods();
//        for (Method method : vehicleMethods) {
//            System.out.println(method.getName());
//            System.out.println(method.getModifiers());
//            System.out.println(method.getReturnType());
//        }

        // call methods , get field value
        //create instance of the class , bcz without instance we cant work with class
        Vehicle car = (Vehicle) vehicleClassOne.newInstance();
        Method driveMethod = vehicleClassOne.getMethod("drive");
        driveMethod.invoke(car);
        Method speedMethod = vehicleClassOne.getMethod("getSpeed", int.class);
        System.out.println(speedMethod.invoke(car, 55));
        System.out.println(vehicleClassOne.getField("speed").get(car));

        // setting field
        Field speedField = vehicleClassOne.getField("speed");
        speedField.set(car, 99);
        System.out.println(vehicleClassOne.getField("speed").get(car));

        // setting accessible for private field
        Field regField = vehicleClassOne.getDeclaredField("registration");
        regField.setAccessible(true);
        regField.set(car, "KA789");
        System.out.println(regField.get(car));

        // calling constructor
        Constructor[] vehicleConstructors = new Constructor[]{vehicleClassOne.getDeclaredConstructor()};
        for(Constructor vehicleConstructor :  vehicleConstructors){
            System.out.println(vehicleConstructor);
            Vehicle newCar = (Vehicle) vehicleConstructor.newInstance();
            System.out.println(newCar);
        }
    }
}
