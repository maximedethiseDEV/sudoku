package com.game.sudoku.game;

import com.game.sudoku.grid.GridEntity;
import com.game.sudoku.grid.GridService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.UUID;

@Path("/game")
public class GameResource {

    private final GridService gridService = new GridService();

    public GameResource() {}

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public UUID get() {
        GameEntity game = new GameEntity(UUID.randomUUID(), gridService.create(LevelPossibility.LOW));

        return game.id();
    }

    @GET
    @Path("/grid-used")
    @Produces(MediaType.APPLICATION_JSON)
    public GridEntity test() {
        GameEntity game = new GameEntity(UUID.randomUUID(), gridService.create(LevelPossibility.HIGH));

        return game.grid();
    }

    @GET
    @Path("/played")
    @Produces(MediaType.APPLICATION_JSON)
    public GameEntity played() {
        GameEntity game = new GameEntity(UUID.randomUUID(), gridService.create(LevelPossibility.LOW));
        return game;
    }
}
