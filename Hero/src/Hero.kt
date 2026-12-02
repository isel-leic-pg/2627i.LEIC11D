import pt.isel.canvas.Canvas
import pt.isel.canvas.KeyEvent

enum class Anim(val spriteCol: Int, val step: Int){
    STAY(1,0), START(2,3), MIDDLE(1,2), END(0,1)
}

fun Anim.next() = when (this) {
    Anim.START -> Anim.MIDDLE
    Anim.MIDDLE -> Anim.END
    Anim.END -> Anim.STAY
    Anim.STAY -> Anim.STAY
}

data class Hero(val actor: Actor, val anim: Anim)

fun Hero.isWalk(): Boolean = anim != Anim.STAY

fun Hero.startMove(k: KeyEvent): Hero {
    if (isWalk())
        return this
    val a = actor.moveByKey(k)
    return Hero(a, if (a.pos!=actor.pos) Anim.START else Anim.STAY)
}

fun Hero.nextAnim(): Hero = copy(anim = anim.next())

fun Canvas.drawHero(h: Hero) {
    val x = h.actor.pos.col * CELL_SIDE - h.actor.turn.dCol * h.anim.step * CELL_SIDE/4
    val y = h.actor.pos.row * CELL_SIDE - h.actor.turn.dRow * h.anim.step * CELL_SIDE/4
    val ySprite = SPRITE_SIDE * h.actor.turn.ordinal
    val xSprite = SPRITE_SIDE * h.anim.spriteCol
    drawImage("hero|$xSprite,$ySprite,$SPRITE_SIDE,$SPRITE_SIDE",x,y,CELL_SIDE,CELL_SIDE)
}