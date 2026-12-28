package bootcamp.snake.game.src.snake.game.scene;

import bootcamp.snake.config.src.snake.config.GameOverConfig;
import bootcamp.snake.config.src.snake.config.WindowConfig;
import bootcamp.snake.graphics.src.snake.graphics.basic.Color;
import bootcamp.snake.graphics.src.snake.graphics.basic.Point;
import bootcamp.snake.graphics.src.snake.graphics.drawable.Text;

public class GameOverText extends Text {

    public GameOverText(int score, WindowConfig windowConfig, GameOverConfig gameOverConfig) {
        super(
            String.format(gameOverConfig.textTemplate(), score),
            new Point(windowConfig.width() / 2 - 70, windowConfig.width() / 2),
            Color.valueOf(gameOverConfig.color())
        );
    }
}
