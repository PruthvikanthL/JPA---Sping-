package com.products.management.runner;
import com.products.management.entity.LaptopEntity;
import javax.persistence.*;
public class LaptopRead {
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
            System.out.println(laptop);
            entityTransaction.commit();
        } catch(PersistenceException e){
            e.printStackTrace();
            entityTransaction.rollback();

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
