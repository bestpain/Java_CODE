package challenges_SOLID.singleResponsibility.valid;

public class Chef extends Employee{
    private final Restaurant currentRestaurant;

    public Chef(int chefId, String chefName,Restaurant restaurant){
        super(chefId, chefName);
        this.currentRestaurant = restaurant;
    }

    public void prepareOrder(){
        while(true){
            Order nextOrder= currentRestaurant.getNextPendingOrder();
            if(nextOrder == null) break;
            nextOrder.markPreparing();
            System.out.println("Order with id: " + nextOrder.getOrderId() + " is preparing.");
            for(Food food: nextOrder.getItemsInOrder()){
                try {
                    Thread.sleep(2000);
                    System.out.println("Item " + food.foodName() +  " in order " + nextOrder.getOrderId() + " has prepared.");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException(e);
                }
            }
            nextOrder.markCooked();
            System.out.println("Order with id: " + nextOrder.getOrderId() + " has prepared.");
            currentRestaurant.markOrderAsPrepared(nextOrder);
        }
    }
}

