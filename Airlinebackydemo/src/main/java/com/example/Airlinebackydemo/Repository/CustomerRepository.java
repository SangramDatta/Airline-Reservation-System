package com.example.Airlinebackydemo.Repository;

import com.example.Airlinebackydemo.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
}
