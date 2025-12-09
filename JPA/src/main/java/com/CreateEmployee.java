package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class CreateEmployee {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            // Make sure this name matches the one in META-INF/persistence.xml
            emf = Persistence.createEntityManagerFactory("Eclipselink_JPA");
            em = emf.createEntityManager();

            em.getTransaction().begin();

            Employee employee = new Employee();
            // DO NOT set ID if it's auto-generated
            employee.setEname("Gopal");
            employee.setSalary(40000);
            employee.setDeg("Technical Manager");

            em.persist(employee);      // persist for NEW entities
            // em.flush();              // not required; commit() will flush
            em.getTransaction().commit();

            System.out.println("Saved Employee with ID: " + employee.getEid());
        } catch (RuntimeException ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace(); // or use a logger
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
}
