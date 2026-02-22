package com.lms.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.AddressDto;
import com.lms.entity.Address;
import com.lms.exception.AddressIdNotFoundException;
import com.lms.repository.AddressRepository;
import com.lms.util.ApiResponse;

@Service
public class AddressService implements IAddressService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    AddressRepository addressRepository;

    // CREATE
    @Override
    public ResponseEntity<ApiResponse<Address>> saveAddress(AddressDto addressDto) {
        Address address = modelMapper.map(addressDto, Address.class);
        addressRepository.save(address);

        ApiResponse<Address> apiResponse = new ApiResponse<>();
        apiResponse.setData(address);
        apiResponse.setMessage("Address Saved Successfully");
        apiResponse.setStatusCode(HttpStatus.OK.value());

        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

    // READ
    @Override
    public ResponseEntity<ApiResponse<Address>> findAddressById(int addressId) {
        Optional<Address> optional = addressRepository.findById(addressId);

        if (optional.isPresent()) {
            ApiResponse<Address> apiResponse = new ApiResponse<>();
            apiResponse.setData(optional.get());
            apiResponse.setMessage("Address Found Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            throw new AddressIdNotFoundException("Address not found for this id");
        }
    }

    // UPDATE
    @Override
    public ResponseEntity<ApiResponse<Address>> updateAddress(int addressId, AddressDto addressDto) {

        Optional<Address> optional = addressRepository.findById(addressId);

        if (optional.isPresent()) {
            Address address = optional.get();
            modelMapper.map(addressDto, address);
            addressRepository.save(address);

            ApiResponse<Address> apiResponse = new ApiResponse<>();
            apiResponse.setData(address);
            apiResponse.setMessage("Address Updated Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            throw new AddressIdNotFoundException("Address not found for this id");
        }
    }

    // DELETE
    @Override
    public ResponseEntity<ApiResponse<String>> deleteAddress(int addressId) {

        if (addressRepository.existsById(addressId)) {

            addressRepository.deleteById(addressId);

            ApiResponse<String> apiResponse = new ApiResponse<>();
            apiResponse.setData("Deleted");
            apiResponse.setMessage("Address Deleted Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            throw new AddressIdNotFoundException("Address not found for this id");
        }
    }
}