package in.strikes;

import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentService {

    private OrderService orderService;

    public PaymentService(@Lazy OrderService orderService) {
        this.orderService = orderService;
        System.out.println("PaymentService created");
   }

    public void pay() {
        System.out.println("Payment done");

        orderService.getOrderDetails();
    }
}