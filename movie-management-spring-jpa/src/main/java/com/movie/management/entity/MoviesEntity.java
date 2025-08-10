package com.movie.management.entity;
import lombok.Data;
import javax.persistence.*;
@Entity
@Data
@Table(name="movies_zone")
@NamedQuery(name="findbyname" ,query = "select a from MoviesEntity a where a.movieName=:name")
@NamedQuery(name="findbygenre",query = "select c from MoviesEntity c where c.genre=:genre")
@NamedQuery(name="findbydirector",query = "select d from MoviesEntity d where d.director=:director")
@NamedQuery(name = "findbyyear",query = "select y from MoviesEntity y where y.releaseyear=:year")
@NamedQuery(name="findbylang",query = "select l from MoviesEntity l where l.language=:lang")
@NamedQuery(name="findbyratings",query = "select r from MoviesEntity r where r.ratings=:rating")
@NamedQuery(name="updategenreanddirector",query = "update MoviesEntity a set a.genre=:genre,a.director=:director where a.movieId=:id and a.movieName=:movie ")
@NamedQuery(name="findallmovies",query = "select a.movieName from MoviesEntity a ")
@NamedQuery(name="findallgenre",query = "select g.genre from MoviesEntity g")
@NamedQuery(name = "findalldirector",query = "select d.director from MoviesEntity d")
@NamedQuery(name="findallyearandlang",query = "select s.releaseyear ,s.language from MoviesEntity s")
public class MoviesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private int movieId;
    @Column(name="movie_name")
    private String movieName;
    @Column(name="genre")
    private String genre;
    @Column(name="director")
    private String director;
    @Column(name="releaseyear")
    private int releaseyear;
    @Column(name="language")
    private String language;
    @Column(name="ratings")
    private double ratings;
}
