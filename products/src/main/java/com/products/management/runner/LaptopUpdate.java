package com.products.management.runner;
import com.products.management.entity.LaptopEntity;
import javax.persistence.*;
public class LaptopUpdate {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory=null;
        EntityManager entityManager=null;
        EntityTransaction entityTransaction=null;

        try {
            entityManagerFactory = Persistence.createEntityManagerFactory("Products-Factary");
            System.out.println("Connection connected successfully");
            entityManager = entityManagerFactory.createEntityManager();
            entityTransaction = entityManager.getTransaction();
            entityTransaction.begin();
            System.out.println("Transaction is started");
            LaptopEntity laptop=entityManager.find(LaptopEntity.class,1);
            if(laptop!=null){
                laptop.setBrand("HP Pro");
                LaptopEntity updated=entityManager.merge(laptop);
                System.out.println("Data was updated");
                System.out.println(updated);
            }
            entityTransaction.commit();
        } catch(PersistenceException e){
            e.printStackTrace();
            if(entityTransaction!=null&entityTransaction.isActive()) {
                entityTransaction.rollback();
                System.out.println("Data was rolledback");
            }
        }
        finally {
            if(entityManagerFactory!=null){
                entityManagerFactory.close();
            }
            if(entityManager!=null){
                entityManager.close();
            }

        }
    }
}
