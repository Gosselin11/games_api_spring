package com.adrar.games.controller;

import com.adrar.games.model.Game;
import com.adrar.games.repository.GameRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class GameController {

    private final GameRepository gameRepository;


    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }


    @GetMapping("/games")
    public ResponseEntity<ArrayList<Game>> getAllGames() {

        ArrayList<Game> games = (ArrayList<Game>) gameRepository.findAll();

        return ResponseEntity
                .ok(games);
    }


    @GetMapping("/game/{id}")
    public ResponseEntity<Game> getGameById(@PathVariable int id) {

        Game game = gameRepository.findById(id).orElse(null);

        return ResponseEntity
                .ok(game);
    }
}