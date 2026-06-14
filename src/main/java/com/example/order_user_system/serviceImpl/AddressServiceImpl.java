package com.example.order_user_system.serviceImpl;

import com.example.order_user_system.entity.Address;
import com.example.order_user_system.repository.AddressRepository;
import com.example.order_user_system.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    @Override
    public Address addAddress(Address address) {

        if (Boolean.TRUE.equals(address.getIsDefault())) {
            Address existing = addressRepository
                    .findByUserIdAndIsDefaultTrue(address.getUser().getId());

            if (existing != null) {
                existing.setIsDefault(false);
                addressRepository.save(existing);
            }
        }

        return addressRepository.save(address);
    }

    @Override
    public List<Address> getUserAddresses(Long userId) {
        return addressRepository.findByUserId(userId);
    }

    @Override
    public Address getDefaultAddress(Long userId) {
        return addressRepository.findByUserIdAndIsDefaultTrue(userId);
    }
}