package ObserverPattern;
import java.util.ArrayList;
import java.util.List;

import DataModels.Order;

public class OrderProcessor {
    private static final OrderObserver[] Observer = null;
    private final List<OrderObserver> Observers = new ArrayList<>();
    public void register(OrderObserver Observer){
        Observers.add(Observer);
    }

    public void unregister(OrderObserver observer){
        Observers.remove(observer);
    }
    
    private void notifyObservers(Order order) {
       for(OrderObserver observer : Observer){
        observer.update(order);
       }
    }
    public void processOrder(Order order){
        System.out.println("\nProcessing order"+ order.Orderid()+"...");
        //...ตรรกะการสั่งซื้อคำสั่งอื่นๆ
        System.out.println("Order processed successfully.");

        notifyObservers(order);//แจ้งเตือนผู้ติดตามทั้งหมด
    }

   
}
