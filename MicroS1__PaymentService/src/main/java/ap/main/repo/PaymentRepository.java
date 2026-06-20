package ap.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import ap.main.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long>{

}
