package com.example.Airlinebackydemo.Repository;

import com.example.Airlinebackydemo.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository
        extends JpaRepository<Admin, Long> {
}
