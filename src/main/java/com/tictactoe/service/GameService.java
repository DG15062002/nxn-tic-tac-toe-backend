package com.tictactoe.service;

import com.tictactoe.model.Game;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameService {

    private final Map<String, Game> games = new ConcurrentHashMap<>();

    public Game createGame(int n) {
        Game game = new Game(n);
        games.put(game.getGameId(), game);
        return game;
    }

    public Game makeMove(String gameId, int row, int col) {
        Game game = games.get(gameId);
        if (game == null) {
            throw new RuntimeException("Game not found");
        }
        game.playMove(row, col);
        return game;
    }

    public Game getGame(String gameId) {
        return games.get(gameId);
    }
}
