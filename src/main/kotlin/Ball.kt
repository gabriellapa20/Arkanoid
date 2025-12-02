import pt.isel.canvas.*

data class Ball(
    val center: Point,
    val vel: Velocity,
    val color: Int = CYAN,
    val radius: Int = 7,
)

private fun Ball.colideLeft(limit: Int = 0) =
    vel.dx < 0 && center.x < limit + radius

private fun Ball.colideRight(limit: Int = MAX_X) =
    vel.dx > 0 && center.x > limit - radius

private fun Ball.colideUp(limit: Int = 0) =
    vel.dy < 0 && center.y < limit + radius


fun Ball.move(): Ball {
    val newVel = Velocity(
        dx = if (colideLeft() || colideRight()) -vel.dx else vel.dx,
        dy = if (colideUp()) -vel.dy else vel.dy
    )
    return copy(
        center = center + newVel,
        vel = newVel
    )
}

fun Canvas.draw(b: Ball) {
    drawCircle(b.center.x, b.center.y, b.radius, b.color)
}

fun Ball.isIn(p: Point): Boolean = distance(center,p) <= radius

fun randomVelocity(): Velocity {
    val dx = (-6..6).random()
    return Velocity(
        dx = if (dx == 0) 1 else dx, // Se for 0, muda para 1
        dy = -4
    )
}