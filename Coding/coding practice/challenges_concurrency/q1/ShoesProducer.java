package challenges_concurrency.q1;

public class ShoesProducer implements Runnable{
    private Shoes[] shoes;
    ShoesProducer(Shoes[] shoes){
        this.shoes = shoes;
    }

    @Override
    public void run() {
        while (true){
            if(shoes.length < 5){

            }
        }
    }
}
