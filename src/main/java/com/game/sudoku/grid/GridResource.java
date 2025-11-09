package com.game.sudoku.grid;

import com.game.sudoku.cell.CellDto;
import com.game.sudoku.game.GameEntity;
import com.game.sudoku.game.LevelPossibility;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.UUID;

@Path("/grid")
public class GridResource {

    private final GridService gridService = new GridService();
    private final GridCrudService gridCrudService = new GridCrudService();

    public GridResource() {}

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<CellDto> get() {

        GameEntity game = new GameEntity(UUID.randomUUID(), gridService.create(LevelPossibility.LOW));

        return gridService.getAllCells(game.grid());
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String create(LevelPossibility level) {
     return gridCrudService.create(level);
    }
}
