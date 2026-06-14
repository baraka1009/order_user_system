package com.example.order_user_system.controller;

import com.example.order_user_system.entity.Address;
import com.example.order_user_system.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public Address add(@RequestBody Address address) {
        return addressService.addAddress(address);
    }

    @GetMapping("/user/{userId}")
    public List<Address> getUserAddresses(@PathVariable Long userId) {
        return addressService.getUserAddresses(userId);
    }

    @GetMapping("/user/{userId}/default")
    public Address getDefault(@PathVariable Long userId) {
        return addressService.getDefaultAddress(userId);
    }
}