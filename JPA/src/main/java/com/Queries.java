package com;
 
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
 
public class Queries{
 
    public static void main(String[] args) {
        EntityManagerFactory emfactory = Persistence.createEntityManagerFactory("Eclipselink_JPA");
        EntityManager entitymanager = emfactory.createEntityManager();
 
        entitymanager.getTransaction().begin();
 
        List<Employee> employees = entitymanager.createQuery("SELECT e FROM Employee e", Employee.class)
                                                .getResultList();
        
 
        System.out.println("==================================================================");
        for(Employee e : employees) {
            System.out.println("Employee ID: " + e.getEid() + ", Name: " + e.getEname());
        }
        System.out.println("==================================================================");
 
 
        entitymanager.getTransaction().commit();
 
       
        entitymanager.createQuery("SELECT e.ename, e.salary FROM Employee e")
                .getResultList();
        
        
        entitymanager.createQuery("SELECT e FROM Employee e WHERE e.salary > 50000", Employee.class)
                .getResultList();
        
        entitymanager.createQuery("SELECT e FROM Employee e WHERE e.deg = 'Manager'", Employee.class)
                .getResultList();
 
        
        entitymanager.getTransaction().begin();
        entitymanager.createQuery(
            "UPDATE Employee e SET e.salary = e.salary * 1.1 WHERE e.deg = 'Developer'")
            .executeUpdate();
        entitymanager.getTransaction().commit();
        
     
        entitymanager.createQuery("DELETE FROM Employee e WHERE e.salary < 30000")
                .executeUpdate();
        entitymanager.getTransaction().commit();
        
        entitymanager.close();
        emfactory.close();
 
 
 
    }
}
 