package com.hibernate.dto;

import java.util.List;
import java.util.Objects;

import com.hibernate.enums.Gender;
import lombok.Data;

@Data
public class OwnerDTO {
	private int id;
	private String firstName;
	private String lastName;
	private Gender gender;
	private String city;
	private String state;
	private String mobileNumber;
	private String emailId;
	private List<PetDTO> petDTOList;

}
