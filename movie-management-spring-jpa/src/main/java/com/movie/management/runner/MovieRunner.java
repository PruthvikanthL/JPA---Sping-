package com.movie.management.runner;

import com.movie.management.entity.MoviesEntity;
import com.movie.management.service.MovieServiceImplimentation;

import java.util.List;

public class MovieRunner {
    public static void main(String[] args) {
        MoviesEntity moviesEntity=new MoviesEntity();
        MovieServiceImplimentation movieServiceImplimentation=new MovieServiceImplimentation();
        moviesEntity.setMovieName("MCA");
        moviesEntity.setGenre("drama");
        moviesEntity.setDirector("sesh");
        moviesEntity.setLanguage("Telugu");
        moviesEntity.setReleaseyear(2020);
        moviesEntity.setRatings(8.0);

        movieServiceImplimentation.save(moviesEntity);

        //readApplication
        moviesEntity=movieServiceImplimentation.readapplication(1);
        System.out.println("Tha Data is "+moviesEntity);

        //update the data
        MoviesEntity moviesEntity1=new MoviesEntity();
        moviesEntity1.setMovieName("Goodachari 2");
        moviesEntity1.setGenre("Thriller");
        moviesEntity1.setDirector("Trivikram");
        moviesEntity1.setLanguage("Telugu");
        moviesEntity1.setReleaseyear(2026);
        moviesEntity1.setRatings(9.9);
        moviesEntity1.setMovieId(1);
        moviesEntity=movieServiceImplimentation.updatApplication(moviesEntity1, moviesEntity1.getMovieId());
        System.out.println("The data is updated is"+moviesEntity);

        // delete data
        moviesEntity=movieServiceImplimentation.deleteApplication(4);
        System.out.println("data was deleted successfully from database"+moviesEntity);

        //findbyname
        moviesEntity=movieServiceImplimentation.findbyname("Goodachari 2");
        if(moviesEntity!=null){
        System.out.println("Data by movie name is"+moviesEntity);}
        else {
            System.out.println("NO data found");
        }

        //findbygenre
        moviesEntity=movieServiceImplimentation.findbygenre("Thriller");
        if(moviesEntity!=null){
        System.out.println("Data found by genre is"+moviesEntity);}
        else{
            System.out.println("NO data was found");
        }

        //findbydirector
        moviesEntity=movieServiceImplimentation.findbydirector("Trivikram");
        if(moviesEntity!=null){
        System.out.println("Data found by director is"+moviesEntity);}
        else{
            System.out.println("No data found");
        }

        //findbyyear
        moviesEntity=movieServiceImplimentation.findbyyear(2009);
        if(moviesEntity!=null){
        System.out.println("Data was found by year"+moviesEntity);}
        else{
            System.out.println("No data found");
        }

        //findbylang
        moviesEntity=movieServiceImplimentation.findbylang("Telugu");
        if(moviesEntity!=null){
        System.out.println("Data was found by lang"+moviesEntity);}
        else{
            System.out.println("no data found");
        }

        //findbyratings
        moviesEntity=movieServiceImplimentation.findbyratings(9.9);
        if(moviesEntity!=null){
        System.out.println("Data was found by ratings"+moviesEntity);}
        else{
            System.out.println("no data found");
        }


        //findall
        List<MoviesEntity> alldata=movieServiceImplimentation.findall();
        if(alldata!=null){
            alldata.forEach(System.out::println);
        }
        else{
            System.out.println("No data found");
        }
        //update
        List<String> dataupdated=movieServiceImplimentation.updategenreanddirector(moviesEntity,"Thriller","Pruthvi",2,"Goodachari");
        if(dataupdated!=null){
            dataupdated.forEach(System.out::println);
        }
        else{
            System.out.println("Data was null");
        }

        //findallmovies
        List<String> list=movieServiceImplimentation.findallmovies();
        if(list!=null){
            list.forEach(System.out::println);
        }
        else{
            System.out.println("No data found for this movies list");
        }
        //findallgenre
        List<String> genre=movieServiceImplimentation.findallgenre();
        if(genre!=null){
            genre.forEach(System.out::println);
        }
        else{
            System.out.println("No data found for this genre list");
        }
        //findalldirectors
        List<String> directors=movieServiceImplimentation.findalldirector();
        if(directors!=null){
            directors.forEach(System.out::println);
        }
        else{
            System.out.println("No data found for this directors list");
        }
        //findallyearandlang
        List<Object[]> yearandlang=movieServiceImplimentation.findallyearandlang();
        if(yearandlang!=null){
            yearandlang.forEach(System.out::println);
        }
        else{
            System.out.println("No data was found for this year and lang list");
        }

    }
}
