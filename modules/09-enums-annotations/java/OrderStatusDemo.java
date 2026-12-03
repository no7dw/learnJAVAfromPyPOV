public class OrderStatusDemo {
    public static void main(String[] args) {
        OrderStatus s = OrderStatus.PENDING;
        System.out.println(s + " -> PAID " + s.canTransitionTo(OrderStatus.PAID));
        System.out.println(s + " -> SHIPPED " + s.canTransitionTo(OrderStatus.SHIPPED));
    }
}
