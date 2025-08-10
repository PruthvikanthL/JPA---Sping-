package com.products.management.runner;
import com.products.management.entity.LaptopEntity;
import javax.persistence.*;
public class LaptopCreate {
    public static void main(String[] args) {
        LaptopEntity laptop=new LaptopEntity();
        laptop.setBrand("ASUS");
        laptop.setProcessor("Intel i11 core");
        laptop.setRam(16);
        laptop.setPrice(50000.00);
        laptop.setWeight(2);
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
            entityManager.persist(laptop);
            System.out.println(laptop);
            entityTransaction.commit();
            System.out.println("Data was saved");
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
