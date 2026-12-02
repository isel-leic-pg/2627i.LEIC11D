import pt.isel.canvas.*

enum class State(val seconds: Int) { STOP(5), WAIT(2), GO(9) }

data class Signal2(val state: State, val time: Int = state.seconds)

fun State.next() = when(this) {//= State.entries[(ordinal+1) % 3]
    State.GO -> State.WAIT
    State.WAIT -> State.STOP
    State.STOP -> State.GO
}

fun Signal2.afterSecond(): Signal2 =
    if (time-1 > 0) copy(time= time-1 )
    else Signal2( state.next() )


const val LR = 100 // Light Radius

fun main() {
    onStart {
        var signal = Signal2( State.GO )
        val cv = Canvas(LR*2, LR*6 , BLUE)
        cv.drawSignal(signal)
        cv.onTimeProgress( 1000 ) {
            signal = signal.afterSecond()
            cv.drawSignal(signal) }
    }
    onFinish { }
}

fun Canvas.drawLight( row: Int , color: Int, isOn: Boolean) {
    drawCircle(LR, (1+row*2)*LR, LR, if ( isOn ) color else BLACK )
}

fun Canvas.drawSignal(s: Signal2) {
    drawLight(0, RED, s.state == State.STOP)
    drawLight(1, YELLOW, s.state == State.WAIT)
    drawLight(2, GREEN, s.state == State.GO)
    drawText(LR - 10, LR + 10 + s.state.ordinal * LR * 2, "${s.time}")
}