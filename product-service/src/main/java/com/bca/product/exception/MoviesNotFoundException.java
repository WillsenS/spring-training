package com.bca.product.exception;

public class MoviesNotFoundException extends RuntimeException{
    private String movieNames;

    public MoviesNotFoundException(String movieNames, String message) {
        super(message);
        this.movieNames = movieNames;
    }

    public String getMovieNames() {
        return movieNames;
    }

    public void setMovieNames(String movieNames) {
        this.movieNames = movieNames;
    }
}
