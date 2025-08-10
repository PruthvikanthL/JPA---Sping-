package com.products.management.runner;
import com.products.management.entity.LaptopEntity;
import javax.persistence.*;
public class LaptopDelete {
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
            LaptopEntity laptop=entityManager.find(LaptopEntity.class,5);
           if(laptop!=null){
               entityManager.remove(laptop);
               System.out.println("Removes your LaptopEntity");
           }
           else{
               System.out.println("LaptopEntity Details not found for Deletion");
           }
            entityTransaction.commit();
        } catch(PersistenceException e){
            e.printStackTrace();
            if(entityTransaction!=null) {
                entityTransaction.rollback();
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
