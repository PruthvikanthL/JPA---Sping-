package com.movie.management.repository;
import com.movie.management.entity.MoviesEntity;
import javax.persistence.*;
import java.util.List;
public class MovieRepositoryImplimentation implements MovieRepository{

private static final EntityManagerFactory entitymanagerfactory=Persistence.createEntityManagerFactory("Movies-world");
public static void closeFactory(){
    if(entitymanagerfactory!=null&&entitymanagerfactory.isOpen()){
        entitymanagerfactory.close();
    }
}

    @Override
    public boolean save(MoviesEntity moviesEntity) {

    EntityManager entityManager =null;
    EntityTransaction entityTransaction=null;
    try{
         entityManager =entitymanagerfactory.createEntityManager();
         entityTransaction=entityManager.getTransaction();
         entityTransaction.begin();
         entityManager.persist(moviesEntity);
        System.out.println("Data was saved"+moviesEntity);
         entityTransaction.commit();
    }catch (PersistenceException e){
        e.printStackTrace();
        if(entityTransaction!=null&&entityTransaction.isActive()){
            entityTransaction.rollback();
        }
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }

    return true;
    }

    @Override
    public MoviesEntity readapplication(int id) {
    EntityManager entityManager=null;
    MoviesEntity moviesEntity=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        moviesEntity=entityManager.find(MoviesEntity.class,id);
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return moviesEntity;
    }

    @Override
    public MoviesEntity updatApplication(MoviesEntity moviesEntity, int id) {
    EntityManager entityManager=null;
    EntityTransaction entityTransaction=null;
    MoviesEntity updates=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        entityTransaction=entityManager.getTransaction();
        updates=entityManager.find(MoviesEntity.class,id);
        entityTransaction.begin();
        if(updates!=null){

            updates.setMovieId(moviesEntity.getMovieId());
            updates.setMovieName(moviesEntity.getMovieName());
            updates.setGenre(moviesEntity.getGenre());
            updates.setDirector(moviesEntity.getDirector());
            updates.setLanguage(moviesEntity.getLanguage());
            updates.setRatings(moviesEntity.getRatings());
            updates.setReleaseyear(moviesEntity.getReleaseyear());
            entityManager.persist(updates);

        }
        entityTransaction.commit();

    }catch (PersistenceException e){
        e.printStackTrace();
        if(entityTransaction!=null&& entityTransaction.isActive()){
            entityTransaction.rollback();
        }
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return updates;
    }

    @Override
    public MoviesEntity deleteApplication(int id) {
    EntityManager entityManager=null;
    MoviesEntity moviesEntity=null;
    EntityTransaction entityTransaction=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        entityTransaction=entityManager.getTransaction();
        moviesEntity=entityManager.find(MoviesEntity.class,id);


        if(moviesEntity!=null){
            entityTransaction.begin();
            entityManager.remove(moviesEntity);
            System.out.println("Data was removed successfully");
            entityTransaction.commit();
        }
        else{
            System.out.println("The Finding data is not found for that particular id");
        }
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&& entitymanagerfactory.isOpen()){
            entityManager.close();
        }
    }
        return moviesEntity;
    }

    @Override
    public MoviesEntity findbyname(String name) {
        EntityManager entityManager=null;
        MoviesEntity moviesEntity=null;
        try{
            entityManager= entitymanagerfactory.createEntityManager();
            moviesEntity=entityManager.createNamedQuery("findbyname",MoviesEntity.class)
                    .setParameter("name",name)
                    .getSingleResult();
            System.out.println("findbyname"+moviesEntity);
        }
        catch (NoResultException e){
            System.out.println("No result found for this movie "+name);
        }
        catch (PersistenceException e){
        e.printStackTrace();
        }
        finally {
            if(entityManager.isOpen()&&entityManager!=null){
                entityManager.close();
            }
        }
        return moviesEntity;
    }

    @Override
    public MoviesEntity findbygenre(String genre) {
    EntityManager entityManager=null;
    MoviesEntity moviesEntity=null;
    try{entityManager=entitymanagerfactory.createEntityManager();
        moviesEntity=entityManager.createNamedQuery("findbygenre",MoviesEntity.class)
                .setParameter("genre",genre)
                .getSingleResult();
        System.out.println("findbygenre"+moviesEntity);
    }
    catch (NoResultException e){
        System.out.println("No result found for this "+genre);
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return moviesEntity;
    }

    @Override
    public MoviesEntity findbydirector(String director) {
    EntityManager entityManager=null;
    MoviesEntity moviesEntity=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        moviesEntity=entityManager.createNamedQuery("findbydirector",MoviesEntity.class)
                .setParameter("director",director)
                .getSingleResult();
        System.out.println("findbydirector"+moviesEntity);
    }
    catch (NoResultException e){
        System.out.println("No result found for this dirctor"+director);
    }
    catch(PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()) {
            entityManager.close();
        }
        }


        return moviesEntity;
    }

    @Override
    public MoviesEntity findbyyear(int year) {
    EntityManager entityManager=null;
    MoviesEntity moviesEntity=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        moviesEntity=entityManager.createNamedQuery("findbyyear",MoviesEntity.class)
                .setParameter("year",year)
                .getSingleResult();
        System.out.println("findbyyear"+moviesEntity);
    } catch (NoResultException e){
        System.out.println("No result found for this for year"+year);
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return moviesEntity;
    }

    @Override
    public MoviesEntity findbylang(String lang) {
    EntityManager entityManager=null;
    MoviesEntity moviesEntity=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        moviesEntity=entityManager.createNamedQuery("findbylang",MoviesEntity.class)
                .setParameter("lang",lang)
                .getSingleResult();
        System.out.println("findbylang"+moviesEntity);
    }
    catch (NoResultException e){
        System.out.println("No Result found for this lang"+lang);
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return moviesEntity;
    }

    @Override
    public MoviesEntity findbyratings(double ratings) {
    EntityManager entityManager=null;
    MoviesEntity moviesEntity=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        moviesEntity=entityManager.createNamedQuery("findbyratings",MoviesEntity.class)
                .setParameter("ratings",ratings)
                .getSingleResult();
        System.out.println("findbyratings"+moviesEntity);
    }
    catch (NoResultException e){
        System.out.println("No result found for this ratings"+ratings);
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return moviesEntity;
    }

    @Override
    public List<MoviesEntity> findall() {
    EntityManager entityManager=null;
    List<MoviesEntity> list=null;
    try{
        entityManager=entitymanagerfactory.createEntityManager();
        TypedQuery<MoviesEntity> typedQuery=entityManager.createQuery("select a from MoviesEntity a",MoviesEntity.class);
        list=typedQuery.getResultList();
        System.out.println("findall: " + list.size() + " records fetched.");
    }
    catch (NoResultException e){
        System.out.println("No Results found");
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&& entityManager.isOpen()){
            entityManager.close();
        }
    }
        return list;
    }

    @Override
    public List<String> updategenreanddirector(MoviesEntity moviesEntity, String genre, String director, int id, String movie) {
    EntityManager entityManager=null;

    try{
        entityManager=entitymanagerfactory.createEntityManager();
        entityManager.getTransaction().begin();
        int isUpdate=entityManager.createNamedQuery("updategenreanddirector")
                .setParameter("genre",genre)
                .setParameter("director",director)
                .setParameter("id",id)
                .setParameter("movie",movie)
                .executeUpdate();
        entityManager.getTransaction().commit();
        MoviesEntity moviesEntity1=entityManager.find(MoviesEntity.class,id);
        System.out.println("Updated :"+moviesEntity1);
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return null;
    }

    @Override
    public List<String> findallmovies() {
    EntityManager entityManager=null;
    List<String> list=null;
    try{
        list=entitymanagerfactory.createEntityManager().createNamedQuery("findallmovies").getResultList();
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return list;
    }

    @Override
    public List<String> findallgenre() {
    EntityManager entityManager=null;
    List<String> list=null;
    try{
        list=entitymanagerfactory.createEntityManager().createNamedQuery("findallgenre").getResultList();
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return list;
    }

    @Override
    public List<String> findalldirector() {
    EntityManager entityManager=null;
    List<String> list=null;
    try{
        list=entitymanagerfactory.createEntityManager().createNamedQuery("findalldirector").getResultList();
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return list;
    }

    @Override
    public List<Object[]> findallyearandlang() {
    EntityManager entityManager=null;
    List<Object[]> list=null;
    try{
        list=entitymanagerfactory.createEntityManager().createNamedQuery("findallyearandlang").getResultList();
    }
    catch (PersistenceException e){
        e.printStackTrace();
    }
    finally {
        if(entityManager!=null&&entityManager.isOpen()){
            entityManager.close();
        }
    }
        return list;
    }
}
