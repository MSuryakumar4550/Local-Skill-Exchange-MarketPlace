package skill.exchange.marketplace.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import skill.exchange.marketplace.entities.Customer;
import skill.exchange.marketplace.repositories.CustomerRepository;

public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public ResponseEntity<String> registerCustomer(String name, String email, String password, String contactNumber,
            String location) {
        if (customerRepository.findByEmail(email) != null) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        Customer customer = new Customer();
        customer.setName(name);
        customer.setEmail(email);
        customer.setPassword(password);
        customer.setMobile(contactNumber);
        customer.setLocation(location);
        customerRepository.save(customer);
        return ResponseEntity.ok("Customer registered successfully");
    }

    public ResponseEntity<String> loginCustomer(String email, String password) {
        Customer customer = customerRepository.findByEmail(email);
        if (customer == null || !customer.getPassword().equals(password)) {
            return ResponseEntity.badRequest().body("Invalid email or password");
        }
        return ResponseEntity.ok("Customer logged in successfully");
    }

    public ResponseEntity<String> updateCustomerProfile(long customerId, String name, String contactNumber,
            String location) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            return ResponseEntity.badRequest().body("Customer not found");
        }
        customer.setName(name);
        customer.setMobile(contactNumber);
        customer.setLocation(location);
        customerRepository.save(customer);
        return ResponseEntity.ok("Customer profile updated successfully");
    }

    public ResponseEntity<String> deleteCustomer(long customerId) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            return ResponseEntity.badRequest().body("Customer not found");
        }
        customerRepository.delete(customer);
        return ResponseEntity.ok("Customer deleted successfully");
    }
}
