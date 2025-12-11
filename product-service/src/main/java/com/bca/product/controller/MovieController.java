package com.bca.product.controller;

import com.bca.product.exception.MoviesNotFoundException;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final List<String> movieDB = new ArrayList<>();

    @PostMapping("/create")
    public String createMovie(@RequestBody Map<String,String> body){
        String movieName = body.get("name");
        movieDB.add(movieName);
        return movieName +" successfully created";
    }

    @GetMapping("/getAll")
    public List<String> getAllMovie(){
        List<String> formattedDB = new ArrayList<>();
        int index = 0;
        for (String movie : movieDB) {
            index++;
            formattedDB.add(index + ". " + movie);
        }
        return formattedDB;
    }

    @PutMapping("/update/{oldName}")
    public String updateMovie(
            @PathVariable("oldName") String oldName, @PathParam("newName") String newName){
        if (!movieDB.contains(oldName)) {
            throw new MoviesNotFoundException(oldName,"Movies not Found in DB");
        }
        movieDB.forEach(each -> {
            if (each.equals(oldName)) {
                int index = movieDB.indexOf(each);
                movieDB.set(index,newName);
            }
        });
        return oldName +" successfully renamed to " + newName;
    }

    @DeleteMapping("/delete/{name}")
    public String deleteMovie(@PathVariable("name") String name){
        if (!movieDB.contains(name)) {
            throw new MoviesNotFoundException(name,"Movies not Found in DB");
        }
        while (movieDB.contains(name)) {
            movieDB.remove(name);
        }
        return name + " removed from DB";
    }
}
