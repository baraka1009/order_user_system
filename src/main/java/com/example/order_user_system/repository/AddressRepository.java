package com.example.order_user_system.repository;

import com.example.order_user_system.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByUserId(Long userId);

    Address findByUserIdAndIsDefaultTrue(Long userId);
}