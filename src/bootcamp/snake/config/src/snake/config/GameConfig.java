package bootcamp.snake.config.src.snake.config;

public record GameConfig(
    WindowConfig window,
    ApplicationConfig application,
    FoodConfig food,
    GameOverConfig gameOver,
    SnakeConfig snake
) {}
