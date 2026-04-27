package com.workintech.ecommercebackend2.util.mapper;

import com.workintech.ecommercebackend2.dto.request.AddressRequestDto;
import com.workintech.ecommercebackend2.dto.response.AddressResponseDto;
import com.workintech.ecommercebackend2.entity.Address;
import com.workintech.ecommercebackend2.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressResponseDto toResponseDto(Address address) {
        return new AddressResponseDto(
                address.getId(),
                address.getTitle(),
                address.getName(),
                address.getSurname(),
                address.getPhone(),
                address.getCity(),
                address.getDistrict(),
                address.getNeighborhood(),
                address.getAddress()
        );
    }

    public Address toEntity(AddressRequestDto dto, User user) {
        Address address = new Address();
        address.setTitle(dto.title());
        address.setName(dto.name());
        address.setSurname(dto.surname());
        address.setPhone(dto.phone());
        address.setCity(dto.city());
        address.setDistrict(dto.district());
        address.setNeighborhood(dto.neighborhood());
        address.setAddress(dto.address());
        address.setUser(user);
        return address;
    }

    public void updateEntity(Address address, AddressRequestDto dto) {
        if (dto.title() != null) address.setTitle(dto.title());
        if (dto.name() != null) address.setName(dto.name());
        if (dto.surname() != null) address.setSurname(dto.surname());
        if (dto.phone() != null) address.setPhone(dto.phone());
        if (dto.city() != null) address.setCity(dto.city());
        if (dto.district() != null) address.setDistrict(dto.district());
        if (dto.neighborhood() != null) address.setNeighborhood(dto.neighborhood());
        if (dto.address() != null) address.setAddress(dto.address());
    }
}