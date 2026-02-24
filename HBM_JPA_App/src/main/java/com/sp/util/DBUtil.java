package com.sp.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBUtil {

	public static EntityManager getConnection() {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("course");
		EntityManager emEntityManager = factory.createEntityManager();
		return emEntityManager;
	}
}

