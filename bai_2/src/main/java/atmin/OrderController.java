package atmin;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/atmin/v1/orders")
public class OrderController {

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order requestOrder) {

        String generatedOrderId = UUID.randomUUID().toString();

        Order temp = new Order(
                generatedOrderId,
                requestOrder.getCustomerName(),
                requestOrder.getAddress(),
                requestOrder.getProductId(),
                requestOrder.getQuantity()
        );
        return new ResponseEntity<>(temp, HttpStatus.CREATED);
    }
}