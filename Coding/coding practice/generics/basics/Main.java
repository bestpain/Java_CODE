package generics.basics;

public class Main {
    public static void main(String[] args) {
        Print resume = new Print();
        resume.setValue(5);
        System.out.println(resume.getValue());
        System.out.println(resume);

        Print<String> text = new Print<>();
        text.setValue("hello world");
        System.out.println(text.getValue());
    }
}
