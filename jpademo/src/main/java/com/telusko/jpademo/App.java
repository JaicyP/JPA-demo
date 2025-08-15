package com.telusko.jpademo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//    	Alien alien=new Alien();
//    	alien.setAname("Anna");
//    	alien.setTech("ML");
//        EntityManagerFactory emf=Persistence.createEntityManagerFactory("Database");
//        EntityManager em=emf.createEntityManager();
//        em.getTransaction().begin();
//        em.persist(alien);
//        em.getTransaction().commit();
//        System.out.println(alien);
    	
    	
    	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Database");
    	EntityManager em=emf.createEntityManager();
    	System.out.println(em.find(Alien.class, 2));
        
    }
}
