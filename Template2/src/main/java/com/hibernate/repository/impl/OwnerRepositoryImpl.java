package com.hibernate.repository.impl;


import com.hibernate.config.DatabaseConfig;
import com.hibernate.entity.Owner;
import com.hibernate.entity.Pet;
import com.hibernate.repository.OwnerRepository;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class OwnerRepositoryImpl implements OwnerRepository {

	private SessionFactory sessionFactory= DatabaseConfig.getSessionFactory();

	@Override
	public void saveOwner(Owner owner) {
		try(Session session=sessionFactory.openSession()) {
			Transaction tx=session.beginTransaction();
			session.persist(owner);
			tx.commit();
		}
	}

	@Override
	public Owner findOwner(int ownerId) {
		try(Session session=sessionFactory.openSession()) {
			return session.find(Owner.class,ownerId);
		}
	}

	@Override
	public Owner findOwnerWithPet(int ownerId) {
		try(Session session=sessionFactory.openSession()){
			Owner owner=session.find(Owner.class,ownerId);
			Hibernate.initialize(owner.getPetList());
			return owner;
		}
	}

	@Override
	public void updatePetDetails(int ownerId, int petId, String petName) {
		try(Session session=sessionFactory.openSession()) {
			Transaction tx=session.beginTransaction();
			Owner owner=session.find(Owner.class,ownerId);
			owner.getPetList().stream().filter(pet -> pet.getId()==petId).findFirst().ifPresent(pet -> pet.setName(petName));
			session.merge(owner);
			tx.commit();
		}
	}

	@Override
	public void deleteOwner(int ownerId) {
		try(Session session=sessionFactory.openSession()) {
			Transaction tx = session.beginTransaction();
			Owner owner = session.find(Owner.class, ownerId);
			session.remove(owner);
			tx.commit();
		}
	}

	@Override
	public void addPet(int ownerId, Pet pet) {
		try(Session session=sessionFactory.openSession()) {
			Transaction tx = session.beginTransaction();
			Owner owner = session.find(Owner.class, ownerId);
			Hibernate.initialize(owner.getPetList().add(pet));
			//owner.getPetList().add(pet);
			session.persist(owner);
			tx.commit();
		}
	}

	@Override
	public void deletePet(int ownerId, int petId) {
		try(Session session=sessionFactory.openSession()) {
			Transaction tx = session.beginTransaction();
			Owner owner = session.find(Owner.class, ownerId);
			owner.getPetList().removeIf(pet -> pet.getId() == petId);
			session.merge(owner);
			tx.commit();
		}
	}
}