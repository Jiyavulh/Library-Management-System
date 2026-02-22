package com.lms.service;

import org.springframework.http.ResponseEntity;
import com.lms.dto.AddressDto;
import com.lms.entity.Address;
import com.lms.util.ApiResponse;

public interface IAddressService {

    ResponseEntity<ApiResponse<Address>> saveAddress(AddressDto addressDto);

    ResponseEntity<ApiResponse<Address>> findAddressById(int addressId);

    ResponseEntity<ApiResponse<Address>> updateAddress(int addressId, AddressDto addressDto);

    ResponseEntity<ApiResponse<String>> deleteAddress(int addressId);
}