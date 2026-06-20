package ap.main.service;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import ap.main.repo.CartRepo;
import ap.main.repo.OrderRepository;
import ap.main.service.clients.PaymentClient;
import ap.main.service.clients.ProductClient;
import ap.product.entity.Product;
import ap.main.entity.*;
@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private PaymentClient paymentClient;
    
    @Autowired
    private CartRepo cr;
    

    public Orders placeOrder(Orders order) {

        Product product = productClient.getProduct(order.getProductId());

        double total = product.getPrice() * order.getQuantity();
        order.setTotalAmount(total);

        Orders saved = repo.save(order);

        Payment payment = new Payment();
        payment.setOrderId(saved.getId());
        payment.setAmount(total);

        paymentClient.pay(payment);

        return saved;
    }

    public Cart findByidid(Long id) {
    	List<Cart>cl=cr.findAll();
    	for(int i=0;i<cl.size();i++) {
    		if(cl.get(i).getId()==id) {
    			return cl.get(i);
    		}
    	}
    	return null;
    }
    
    public String den(PaymentPayingObject po) {
    	Long ap = po.getCartid();
		Cart cart = findByidid(ap);

		Product p = productClient.getProduct(cart.getPid());
		Double t = (p.getPrice() * cart.getQuantity());
		
		if (t.equals(po.getPaymoney())) {
			System.out.println("inside");
			Orders orde = new Orders();
			orde.setProductId(p.getId());
			orde.setQuantity(cart.getQuantity());

			Orders aps = placeOrder(orde);
			return "Order Placed";

		} else {
			return "Order Not Placed";
		}
    }
    
    
    
    
}