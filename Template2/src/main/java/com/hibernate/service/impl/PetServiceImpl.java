package com.hibernate.service.impl;

import java.util.Objects;

import com.hibernate.config.PropertiesConfig;
import com.hibernate.dto.PetDTO;
import com.hibernate.entity.Owner;
import com.hibernate.entity.Pet;
import com.hibernate.exception.OwnerNotFoundException;
import com.hibernate.exception.PetNotFoundException;
import com.hibernate.repository.PetRepository;
import com.hibernate.repository.impl.PetRepositoryImpl;
import com.hibernate.service.PetService;
import com.hibernate.util.MapperUtil;

public class PetServiceImpl implements PetService{
	private PetRepository petRepository;
	private static final String OWNER_NOT_FOUND="owner.not.found";
	private static final String PET_NOT_FOUND="pet.not.found";

	@Override
	public PetDTO findPet(int petId) throws PetNotFoundException {
		Pet pet =petRepository.findPet(petId);
		if (Objects.isNull(pet)){
			throw new PetNotFoundException(String.format(PET_NOT_FOUND,petId));
		}
		return MapperUtil.convertPetEntityToDtoWithoutOwner(pet);
	}

	@Override
	public PetDTO findPetWithOwner(int petId) throws PetNotFoundException {
		Pet pet =petRepository.findPetWithOwner(petId);
		if (Objects.isNull(pet)){
			throw new PetNotFoundException(String.format(PET_NOT_FOUND,petId));
		}
		return MapperUtil.convertPetEntityToDto(pet);
	}
}
