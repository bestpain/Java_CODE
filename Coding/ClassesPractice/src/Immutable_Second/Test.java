package Immutable_Second;

public class Test {
    public static void main(String[] args) {
//        Person jane = new Person();
//        jane.setName("Jane");
//        Person jim = new Person();
//        jim.setName("Jim");
//        Person joe = new Person();
//        joe.setName("Joe");
//        Person john = new Person();
//        john.setName("John");
//        john.setDob("05/05/1900");
//        john.setKids(new Person[]{jane, jim, joe});
//        System.out.println(john);
//        john.setName("Jacob");
//        john.setKids(new Person[]{new Person(), new Person()});
//        System.out.println(john);

        Person jane = new Person("Jane", "01/01/1930");
        Person jim = new Person("Jim", "02/02/1932");
        Person joe = new Person("Joe", "03/03/1934");

        Person[] johnKids = {jane,jim,joe};
        Person john= new Person("John","01/08/1960",johnKids);
        System.out.println(john);

        john.setKids(new Person[]{new Person("Ann", "04/04/1930")});
        System.out.println(john);

        Person[] kids = john.getKids();
        kids[0] = jim;
        System.out.println(john);

        // reassigning the reference
        kids = null;
        System.out.println(john);

        // this is modifying the reference to john kids
        john.setKids(kids);
        System.out.println(john);

        System.out.println("--------------------");

        PersonRecord janeP = new PersonRecord("Jane", "01/01/1930");
        PersonRecord jimP = new PersonRecord("Jim", "02/02/1932");
        PersonRecord joeP = new PersonRecord("Joe", "03/03/1934");

        PersonRecord[] johnKidsP = {janeP,jimP,joeP};
        PersonRecord johnP= new PersonRecord("John","01/08/1960",johnKidsP);
        System.out.println(johnP);

        PersonRecord johnCopy = new PersonRecord("John","05/08/1986");
        System.out.println(johnCopy);

        PersonRecord[] kidsP = johnCopy.kids();
        kidsP[0] = jimP;
        kidsP[1] = new PersonRecord("Ann","5/9/2000");
        System.out.println(johnCopy);

        johnKidsP[0] = new PersonRecord("Ann","5/9/2000");
        System.out.println(johnP);
    }
}
