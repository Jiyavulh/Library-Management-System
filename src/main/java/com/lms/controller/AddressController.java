package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.dto.AddressDto;
import com.lms.entity.Address;
import com.lms.service.IAddressService;
import com.lms.util.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    IAddressService addressService;

    @Operation(operationId = "createAddress",
            summary = "Adding Address",
            description = "This rest end point is used to create one address")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "create and return address entity")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<Address>> saveAddress(@Valid @RequestBody AddressDto addressDto) {
        return addressService.saveAddress(addressDto);
    }

    @Operation(operationId = "fetchAddress",
            summary = "fetching one address",
            description = "This rest end point fetch address using address id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "fetch address using address id and return address entity"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "address for this id not found")
    })
    @GetMapping("/{addressId}")
    public ResponseEntity<ApiResponse<Address>> findAddressById(@PathVariable int addressId) {
        return addressService.findAddressById(addressId);
    }

    @Operation(operationId = "updateAddress",
            summary = "updating one address",
            description = "This rest end point updates address using address id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "address updated successfully and return address entity"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "address for this id not found")
    })
    @PutMapping("/{addressId}")
    public ResponseEntity<ApiResponse<Address>> updateAddress(
            @PathVariable int addressId,
            @RequestBody AddressDto addressDto) {
        return addressService.updateAddress(addressId, addressDto);
    }

    @Operation(operationId = "deleteAddress",
            summary = "deleting one address",
            description = "This rest end point deletes address using address id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "address deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "address for this id not found")
    })
    @DeleteMapping("/{addressId}")
    public ResponseEntity<ApiResponse<String>> deleteAddress(@PathVariable int addressId) {
        return addressService.deleteAddress(addressId);
    }
}