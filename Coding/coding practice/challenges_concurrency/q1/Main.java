package challenges_concurrency.q1;


public class Main {
    //create a producer ,shoes warehouse
    //producer will run on seperate thread and create shoes every 3 sec
    //after producing will put into the main thread queue, if queue is full then wait for notify
    //consumer running on seperate thread will also wait and notify

    public static void main(String[] args) {
        ShoesWarehouse warehouse = new ShoesWarehouse();

    }

}
