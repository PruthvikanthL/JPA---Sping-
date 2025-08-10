package com.movie.management.repository;

import com.movie.management.entity.MoviesEntity;

import java.util.List;

public interface MovieRepository {
    boolean save(MoviesEntity moviesEntity);
    MoviesEntity readapplication(int id);
    MoviesEntity updatApplication(MoviesEntity moviesEntity,int id);
    MoviesEntity deleteApplication(int id);
    MoviesEntity findbyname(String name);
    MoviesEntity findbygenre(String genre);
    MoviesEntity findbydirector(String director);
    MoviesEntity findbyyear(int year);
    MoviesEntity findbylang(String lang);
    MoviesEntity findbyratings(double ratings);
    List<MoviesEntity> findall();
    List<String> updategenreanddirector(MoviesEntity moviesEntity,String genre,String director,int id,String movie);
    List<String> findallmovies();
    List<String> findallgenre();
    List<String> findalldirector();
    List<Object[]> findallyearandlang();
}
