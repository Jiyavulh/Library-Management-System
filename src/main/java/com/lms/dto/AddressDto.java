package com.lms.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressDto {
	private int addressId;
	@Min(value =1, message ="do not give negative or zero")//number >=1
	private int houseNumber;
	@NotBlank(message ="area cannot be blank")//no empty
	private String area;
	@NotBlank
	@NotNull
	private String city;
	@NotNull //not null values
	private String state;
	private String country;
	@Digits(integer =6,fraction =0)//max 6 digit int value
	private long pincode;
}
