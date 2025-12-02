data class Game(
    val balls: List<Ball>,
    val racket: Racket,
    val spawned: Boolean = false
)

fun Game.evolve(): Game {
    val newBalls = balls
        .map { it.move() }
        .map { it.reflect(racket) }
        .filter { it.center.y < MAX_Y }
    return this.copy(balls = newBalls)
}

fun Game.addBall(): Game {
    val newBall = Ball(
        center = Point(MAX_X / 2, MAX_Y-13),
        vel = randomVelocity()
    )
    return this.copy(balls = balls + newBall, spawned = true)
}

fun Game.moveRacket(newX: Int): Game {
    val halfRacket = RACKET_WIDTH / 2
    val limiteX = when {
        newX < halfRacket -> halfRacket
        newX > MAX_X - halfRacket -> MAX_X - halfRacket
        else -> newX
    }
    return this.copy(racket = racket.copy(x = limiteX))
}