package com.mca.curd;

import java.util.Arrays;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.mca.entity.Actors;
import com.mca.entity.Movies;


public class Save {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		Movies movie = new Movies();
		movie.setMid(101);
		movie.setMname("Sholey");

		Actors a1 = new Actors();
		a1.setAid(111);
		a1.setName("Amitabh bachan");

		Actors a2 = new Actors();
		a2.setAid(222);
		a2.setName("Basanti");

		movie.setActors(Arrays.asList(a1, a2));

		et.begin();
		em.persist(movie);
		em.persist(a2);
		em.persist(a1);
		et.commit();

		System.out.println("Saved");
	}
}