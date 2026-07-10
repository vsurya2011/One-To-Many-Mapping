package com.hibernate.repository.impl;


import com.hibernate.config.DatabaseConfig;
import com.hibernate.entity.Owner;
import com.hibernate.entity.Pet;
import com.hibernate.repository.PetRepository;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class PetRepositoryImpl implements PetRepository {

	private SessionFactory sessionFactory= DatabaseConfig.getSessionFactory();
	@Override
	public Pet findPet(int petId) {
		try(Session session= sessionFactory.openSession()) {
			return session.find(Pet.class,petId);
		}
	}

	@Override
	public Pet findPetWithOwner(int petId) {
		try(Session session=sessionFactory.openSession()) {
			Pet pet = session.find(Pet.class, petId);
			Hibernate.initialize(pet.getOwner());
			return pet;
		}
	}

}
