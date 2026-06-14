package com.example.order_user_system.service;

import com.example.order_user_system.entity.Address;

import java.util.List;

public interface AddressService {

    Address addAddress(Address address);

    List<Address> getUserAddresses(Long userId);

    Address getDefaultAddress(Long userId);
}