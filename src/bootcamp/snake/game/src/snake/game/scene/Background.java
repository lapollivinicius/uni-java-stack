package bootcamp.snake.game.src.snake.game.scene;

import bootcamp.snake.graphics.src.snake.graphics.basic.Color;
import bootcamp.snake.graphics.src.snake.graphics.drawable.Rect;

public class Background extends Rect {

    public Background(int width, int height, Color color) {
        super(0, 0, width, height);
        setColor(color);
    }
}
