package ap.main.controller;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ap.main.entity.Cart;
import ap.main.entity.Orders;
import ap.main.entity.Payment;
import ap.main.entity.PaymentPayingObject;
import ap.main.repo.CartRepo;
import ap.main.repo.PaymentRepository;
import ap.main.service.OrderService;
import ap.main.service.clients.ProductClient;
import ap.product.entity.Product;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private OrderService service;

	@Autowired
	private CartRepo cr;

	@Autowired
	private ProductClient productClient;

	@PostMapping("/addincart")
	public Cart addincart(@RequestBody Cart cart) {
		Product p = productClient.getProduct(cart.getPid());
		Double t = (p.getPrice() * cart.getQuantity());
		cart.setTotalmoney(t);
		Cart c2 = cr.save(cart);

		return c2;

	}

	@PostMapping("/paying")
	public String addincsart(@RequestBody PaymentPayingObject po) {
		return service.den(po);
	}

	@PostMapping("/placeOrder")
	public Orders place(@RequestBody Orders order) {
		return service.placeOrder(order);
	}
}

//----