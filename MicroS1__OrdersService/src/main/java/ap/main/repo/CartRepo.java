package ap.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import ap.main.entity.Cart;
import ap.main.entity.Orders;

public interface CartRepo extends JpaRepository<Cart,Long> {

}

