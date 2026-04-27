package com.workintech.ecommercebackend2.service;

import com.workintech.ecommercebackend2.dto.request.AddressRequestDto;
import com.workintech.ecommercebackend2.dto.response.AddressResponseDto;
import com.workintech.ecommercebackend2.entity.Address;
import com.workintech.ecommercebackend2.entity.User;
import com.workintech.ecommercebackend2.exception.ResourceNotFoundException;
import com.workintech.ecommercebackend2.repository.AddressRepository;
import com.workintech.ecommercebackend2.repository.UserRepository;
import com.workintech.ecommercebackend2.util.mapper.AddressMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final AddressMapper addressMapper;

    @Override
    public List<AddressResponseDto> getAll(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
        return addressRepository.findByUserId(user.getId())
                .stream()
                .map(addressMapper::toResponseDto)
                .toList();
    }

    @Override
    public AddressResponseDto add(AddressRequestDto dto, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
        Address address = addressMapper.toEntity(dto, user);
        return addressMapper.toResponseDto(addressRepository.save(address));
    }

    @Override
    public AddressResponseDto update(Long id, AddressRequestDto dto) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found: " + id));
        addressMapper.updateEntity(address, dto);
        return addressMapper.toResponseDto(addressRepository.save(address));
    }

    @Override
    public void delete(Long id) {
        addressRepository.deleteById(id);
    }
}
