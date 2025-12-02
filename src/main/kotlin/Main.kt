import pt.isel.canvas.*

const val MAX_X = 400
const val MAX_Y = 600
const val FRAME_RATE = 10
const val BALL_SPAWN_TIME = 5000

fun main() {
    onStart {
        val arena = Canvas(MAX_X, MAX_Y, BLACK)
        var game = Game(
            balls = listOf(),
            racket = Racket(MAX_X / 2)
        )

        arena.onTimeProgress(FRAME_RATE) {
            game = game.evolve()
            arena.erase()
            arena.draw(game)
        }

        arena.onTimeProgress(FRAME_RATE*2) {
            if (game.balls.isEmpty() && game.spawned)
                arena.close()
        }

        arena.onTimeProgress(BALL_SPAWN_TIME) {
            game = game.addBall()
        }

        arena.onMouseMove { me ->
            game = game.moveRacket(me.x)
        }
    }
    onFinish {}
}

fun Canvas.draw(g: Game) {
    g.balls.forEach { draw(it) }
    draw(g.racket)
    drawText(MAX_X/2,MAX_Y-20,"${g.balls.size}", WHITE)

}