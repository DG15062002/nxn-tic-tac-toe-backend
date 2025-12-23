package com.tictactoe.controller;

import com.tictactoe.model.Game;
import com.tictactoe.service.GameService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/game")
@CrossOrigin
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Game create(@RequestParam int n) {
        return service.createGame(n);
    }

    @PostMapping("/{id}/move")
    public Game move(@PathVariable String id,
                     @RequestParam int row,
                     @RequestParam int col) {
        return service.makeMove(id, row, col);
    }

    @GetMapping("/{id}")
    public Game get(@PathVariable String id) {
        return service.getGame(id);
    }
}
