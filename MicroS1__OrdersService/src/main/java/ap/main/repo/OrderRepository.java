package ap.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import ap.main.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders,Long> {

}
