package skill.exchange.marketplace.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import skill.exchange.marketplace.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Customer findByEmail(String email);
}
