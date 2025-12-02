import pt.isel.canvas.*

const val RACKET_WIDTH = 90
const val RACKET_Y = 520
const val RACKET_HEIGHT = 10

data class Racket(val x: Int)

fun Canvas.draw(r: Racket) {
    val left = r.x - RACKET_WIDTH / 2
    val top = RACKET_Y
    drawRect(left, top, RACKET_WIDTH, RACKET_HEIGHT, WHITE)
}

fun Ball.reflect(racket: Racket): Ball {
    val colliY = vel.dy > 0 && center.y + radius >= RACKET_Y
    val racketLeft = racket.x - RACKET_WIDTH / 2
    val colliX = center.x in racketLeft..(racketLeft + RACKET_WIDTH)

    if (colliY && colliX) {
        val reX = center.x - racketLeft

        val zone = when {
            reX < 10 -> 0
            reX in 11..25 -> 1
            reX in 26..65 -> 2
            reX in 66..80 -> 3
            else -> 4
        }

        val dxAdjust = when (zone) {
            0 -> -3
            1 -> -1
            2 -> 0
            3 -> 1
            4 -> 3
            else -> 0
        }

        val newDx = vel.dx + dxAdjust
        val limitedDx = when {
            newDx < -MAX_DX -> -MAX_DX
            newDx > MAX_DX -> MAX_DX
            else -> newDx
        }

        val newVel = Velocity(limitedDx, -vel.dy)

        val adjustedCenter = center.copy(y = RACKET_Y - radius)

        return copy(
            center = adjustedCenter + newVel,
            vel = newVel
        )
    }

    return this
}