package Immutable_First;

import Immutable_First.generic.BaseClass;
import Immutable_First.specific.ChildClass;

public class Test {
    public static void main(String[] args){
        BaseClass parent= new BaseClass();
        ChildClass child = new ChildClass();
        BaseClass childReferredToAsBase= new ChildClass();

        parent.recommendedMethod();
        System.out.println("----------");
        childReferredToAsBase.recommendedMethod();
        System.out.println("----------");
        child.recommendedMethod();

        System.out.println("static calls----------");
        parent.recommendedStatic();
        System.out.println("----------");
        childReferredToAsBase.recommendedStatic();
        System.out.println("----------");
        child.recommendedStatic();

        System.out.println("----------");
        BaseClass.recommendedStatic();
        ChildClass.recommendedStatic();

        String xArg = "This is article:";
        StringBuilder yArg = new StringBuilder("It is string builder class.");
        System.out.println("Before:::" + yArg);
        doXYZ(xArg ,20, yArg);
        System.out.println("After:::" + yArg);

        //passing objects reference as method arguments which modifies the original string
        StringBuilder tracker = new StringBuilder("Step 1 is abc");
        Logger.logToConsole(tracker);
        tracker.append(", Step 2 is xyz.");
        Logger.logToConsole(tracker);
        System.out.println("After logging tracker = "+ tracker);

        //passing new String as method arguments
        StringBuilder tracker1 = new StringBuilder("Step 1 is abc");
        Logger.logToConsole(tracker1.toString());
        tracker1.append(", Step 2 is xyz.");
        Logger.logToConsole(tracker1.toString());
        System.out.println("After logging tracker = "+ tracker1);

    }

    public static void doXYZ(String x, int y, final StringBuilder z){
        final String c =x+y;
        System.out.println(c);
        x = "WHY";
        z.append(y);
    }
}
