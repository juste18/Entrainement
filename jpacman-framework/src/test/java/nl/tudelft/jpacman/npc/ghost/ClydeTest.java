package nl.tudelft.jpacman.npc.ghost;

import nl.tudelft.jpacman.board.BoardFactory;
import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.level.*;
import nl.tudelft.jpacman.sprite.PacManSprites;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ClydeTest {
    private final PacManSprites pacManSprites = new PacManSprites();
    private final PlayerFactory playerFactory = new PlayerFactory(pacManSprites);
    private final GhostFactory ghostFactory = new GhostFactory(pacManSprites);
    private final LevelFactory levelFactory = new LevelFactory(pacManSprites, ghostFactory);
    private final BoardFactory boardFactory = new BoardFactory(pacManSprites);
    MapParser ghostMapParser = new GhostMapParser(levelFactory, boardFactory, ghostFactory);

    @Test
    void distanceGreaterThan8AndPathBlockedTest() {
        List<String> map = Arrays.asList(
            "#############",
            "#C#        P#",
            "#############"
        );

        Level level = ghostMapParser.parseMap(map);
        Player pacman = playerFactory.createPacMan();
        level.registerPlayer(pacman);

        Clyde clyde = Navigation.findUnitInBoard(Clyde.class, level.getBoard());
        assertNotNull(clyde);
        Optional<Direction> direction = clyde.nextAiMove();
        assertEquals(Optional.empty(), direction);
    }

    @Test
    void distanceGreaterThan8AndPathFreeTest() {
        List<String> map = Arrays.asList(
            "#############",
            "#C         P#",
            "#############"
        );
        Level level = ghostMapParser.parseMap(map);
        Player pacman = playerFactory.createPacMan();
        level.registerPlayer(pacman);
        Clyde clyde = Navigation.findUnitInBoard(Clyde.class, level.getBoard());
        assertNotNull(clyde);
        Optional<Direction> direction = clyde.nextAiMove();
        assertEquals(Optional.of(Direction.EAST), direction);
    }

    @Test
    void distanceGreaterThan8AndPathMultiplesTest(){
        List<String> map = Arrays.asList(
            "#   #########",
            "#C#        P#",
            "#   #########"
        );
        Level level = ghostMapParser.parseMap(map);
        Player pacman = playerFactory.createPacMan();
        level.registerPlayer(pacman);
        Clyde clyde = Navigation.findUnitInBoard(Clyde.class, level.getBoard());
        assertNotNull(clyde);
        Direction direction = clyde.nextAiMove().orElse(null);
        assertTrue(List.of(Direction.NORTH, Direction.SOUTH).contains(direction));
    }

    @Test
    void distanceLessThan8AndPathBlockedTEst() {
        List<String> map = Arrays.asList(
            "##########",
            "#C#     P#",
            "##########"
        );
        Level level = ghostMapParser.parseMap(map);
        Player pacman = playerFactory.createPacMan();
        level.registerPlayer(pacman);
        Clyde clyde = Navigation.findUnitInBoard(Clyde.class, level.getBoard());
        assertNotNull(clyde);
        Optional<Direction> direction = clyde.nextAiMove();
        assertEquals(Optional.empty(), direction);
    }
}
