package com.movie.management.service;
import com.movie.management.entity.MoviesEntity;
import com.movie.management.repository.MovieRepository;
import com.movie.management.repository.MovieRepositoryImplimentation;
import java.util.List;
public class MovieServiceImplimentation implements MovieService{
    MovieRepository movieRepository=new MovieRepositoryImplimentation();
    @Override
    public boolean save(MoviesEntity moviesEntity) {
        if(isvalid(moviesEntity)){
            System.out.println("Data is valid");
             return movieRepository.save(moviesEntity);
        }
        else {
            System.out.println("Data is not valid there is fault in data");
            return false;
        }

    }
    @Override
    public MoviesEntity readapplication(int id) {
        return movieRepository.readapplication(id);
    }
    @Override
    public MoviesEntity updatApplication(MoviesEntity moviesEntity, int id) {
        return movieRepository.updatApplication(moviesEntity,id);
    }
    @Override
    public MoviesEntity deleteApplication(int id) {
        return movieRepository.deleteApplication(id);
    }

    boolean isvalid(MoviesEntity moviesEntity){
        if(moviesEntity.getMovieName()==null){
            System.out.println("Movie name is null");
            return false;
        }
        if(moviesEntity.getGenre()==null){
            System.out.println("Movie genre is null");
            return false;
        }
        if(moviesEntity.getDirector()==null){
            System.out.println("Movie Director is null");
            return false;
        }
        if(moviesEntity.getLanguage()==null){
            System.out.println("Movie language is null");
            return false;
        }
        return true;
    }

    @Override
    public MoviesEntity findbyname(String name) {
        return movieRepository.findbyname(name);
    }

    @Override
    public MoviesEntity findbygenre(String genre) {
        return movieRepository.findbygenre(genre);
    }

    @Override
    public MoviesEntity findbydirector(String director) {
        return movieRepository.findbydirector(director);
    }

    @Override
    public MoviesEntity findbyyear(int year) {
        return movieRepository.findbyyear(year);
    }

    @Override
    public MoviesEntity findbylang(String lang) {
        return movieRepository.findbylang(lang);
    }

    @Override
    public MoviesEntity findbyratings(double ratings) {
        return movieRepository.findbyratings(ratings);
    }

    @Override
    public List<MoviesEntity> findall() {
        return movieRepository.findall();
    }

    @Override
    public List<String> updategenreanddirector(MoviesEntity moviesEntity, String genre, String director, int id, String movie) {
        return movieRepository.updategenreanddirector(moviesEntity,genre,director,id,movie);
    }

    @Override
    public List<String> findallmovies() {
        return movieRepository.findallmovies();
    }

    @Override
    public List<String> findallgenre() {
        return movieRepository.findallgenre();
    }

    @Override
    public List<String> findalldirector() {
        return movieRepository.findalldirector();
    }

    @Override
    public List<Object[]> findallyearandlang() {
        return movieRepository.findallyearandlang();
    }
}
