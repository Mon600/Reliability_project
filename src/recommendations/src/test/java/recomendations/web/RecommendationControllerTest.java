package recomendations.web;

import org.junit.jupiter.api.Test;
import recomendations.exceptions.BadRequestException;
import recomendations.exceptions.InternalErrorException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RecommendationControllerTest {
    @Test
    void repeatsFailureAndSuccessSequence() {
        RecommendationController controller = new RecommendationController();
        for (int i = 0; i < 2; i++) {
            assertThrows(InternalErrorException.class, controller::getRecommendations);
            assertEquals(List.of(0, 1, 2, 3, 4), controller.getRecommendations().gamesId());
            assertThrows(BadRequestException.class, controller::getRecommendations);
        }
    }
}
