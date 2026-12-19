
package com.example.Airlinebackydemo.controller;

import com.example.Airlinebackydemo.Entity.Customer;
import com.example.Airlinebackydemo.Repository.CustomerRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // check all customer
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Register
    @PostMapping
    public ResponseEntity<Customer> registerCustomer(
            @RequestBody Customer customer) {

        // ID
        customer.setCustomerId(null);

        Customer savedCustomer = customerRepository.save(customer);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedCustomer);
    }

    //user:-Customer ID
    // pass:-First NameDOB
    @PostMapping("/login")
    public ResponseEntity<?> loginCustomer(
            @RequestBody Map<String, String> credentials) {

        try {
            String username = credentials.get("username");
            String password = credentials.get("password");

            if (username == null || password == null) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Invalid Customer ID or password"));
            }
            Long customerId = Long.parseLong(username);

            Customer customer = customerRepository
                    .findById(customerId)
                    .orElse(null);
            if (customer == null
                    || customer.getFirstName() == null
                    || customer.getDob() == null) {

                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Invalid Customer ID or password"));
            }
            String expectedPassword = customer.getFirstName()
                    + customer.getDob().format(
                    DateTimeFormatter.BASIC_ISO_DATE);
            if (!expectedPassword.equals(password)) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Invalid Customer ID or password"));
            }
            return ResponseEntity.ok(Map.of(
                    "customerId", customer.getCustomerId(),
                    "firstName", customer.getFirstName()
            ));

        } catch (NumberFormatException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid Customer ID or password"));
        }
    }
// kill customer
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {

        if (!customerRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Customer not found."));
        }

        try {
            customerRepository.deleteById(id);

            return ResponseEntity.ok(
                    Map.of("message", "Customer deleted successfully.")
            );

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of(
                            "message",
                            "Cannot delete this customer. The customer may have existing bookings."
                    ));
        }
    }
}
