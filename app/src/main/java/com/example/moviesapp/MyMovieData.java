package com.example.moviesapp;

public class MyMovieData {
    private int movieId;
    private String movieName;
    private String moviDate;
    private String movieImage;

    public MyMovieData(int movieId,String movieName, String moviDate, String movieImage) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.moviDate = moviDate;
        this.movieImage = movieImage;


    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public void setMoviDate(String moviDate) {
        this.moviDate = moviDate;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setMoviData(String moviDate) {
        this.moviDate = moviDate;
    }

    public void setMovieImage(String movieImage) {
        this.movieImage = movieImage;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getMoviDate() {
        return moviDate;
    }

    public String getMovieImage() {
        return movieImage;
    }

}
