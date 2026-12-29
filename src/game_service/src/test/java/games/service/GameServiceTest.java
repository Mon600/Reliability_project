package games.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GameServiceTest {
    private final GameService service = new GameService();

    @Test
    void returnsTitlesInRequestedOrder() {
        assertEquals(List.of("Minecraft", "Standoff 2", "Minecraft"),
                service.getGamesByIds(List.of(1, 0, 1)));
    }

    @Test
    void rejectsUnknownIds() {
        assertThrows(IndexOutOfBoundsException.class, () -> service.getGamesByIds(List.of(-1)));
        assertThrows(IndexOutOfBoundsException.class, () -> service.getGamesByIds(List.of(5)));
    }

    @Test
    void returnsEmptyListForEmptyRequest() {
        assertEquals(List.of(), service.getGamesByIds(List.of()));
    }
}
