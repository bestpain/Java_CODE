package Immutable_First.specific;

import Immutable_First.generic.BaseClass;

public class ChildClass extends BaseClass {
    @Override
    protected void optionalMethod() {
        System.out.println("[ChildClass.optionalMethod] extra stuff here.");
        super.optionalMethod();
    }

//    @Override
//    public void recommendedMethod() {
//        System.out.println("[ChildClass.recommendedMethod] I will do things my way.");
//        optionalMethod();
//    }

    public void mandatoryMethod(){
        System.out.println("[ChildClass.mandatoryMethod]: Non-Negotiable!.");
    }

    public static void recommendedStatic(){
        System.out.println("[ChildClass.recommendedStatic]: Best way to do it.");
        optionalStatic();
//        mandatoryStatic();
    }
}
