package it.dandandin.colors

import android.app.Activity
import android.os.Build
import android.view.Display
import android.view.MotionEvent
import android.view.ViewConfiguration
import kotlin.math.abs

/**
 * Su Android Auto (app proiettata sul display dell'auto) il filtro anti-palmo
 * del telefono scambia molti tocchi per un palmo: l'app riceve ACTION_DOWN e,
 * pochi ms dopo, ACTION_CANCEL al posto di ACTION_UP ("InputReader: Canceling
 * pointer 0 for the palm event was detected"), quindi il click si perde.
 *
 * Solo sul display dell'auto, un CANCEL che arriva subito dopo il DOWN, con un
 * dito solo e senza spostamenti, viene trasformato in UP: il click scatta alla
 * pressione. Sul telefono non cambia nulla.
 */
class CarPalmRejectionWorkaround(private val activity: Activity) {

    private var tracking = false
    private var moved = false
    private var downTime = 0L
    private var downX = 0f
    private var downY = 0f
    private val touchSlop = ViewConfiguration.get(activity).scaledTouchSlop

    /**
     * Restituisce l'evento da passare a super.dispatchTouchEvent: lo stesso
     * evento, oppure una copia trasformata in ACTION_UP (da riciclare con
     * [recycleIfCopy]).
     */
    fun process(ev: MotionEvent): MotionEvent {
        when (ev.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                tracking = isOnCarDisplay()
                moved = false
                downTime = ev.eventTime
                downX = ev.x
                downY = ev.y
            }
            MotionEvent.ACTION_MOVE -> {
                if (abs(ev.x - downX) > touchSlop || abs(ev.y - downY) > touchSlop) moved = true
            }
            MotionEvent.ACTION_POINTER_DOWN -> tracking = false
            MotionEvent.ACTION_UP -> tracking = false
            MotionEvent.ACTION_CANCEL -> {
                val convert = tracking && !moved && ev.pointerCount == 1 &&
                    ev.eventTime - downTime <= MAX_CANCEL_DELAY_MS
                tracking = false
                if (convert) {
                    return MotionEvent.obtain(ev).apply { action = MotionEvent.ACTION_UP }
                }
            }
        }
        return ev
    }

    fun recycleIfCopy(original: MotionEvent, processed: MotionEvent) {
        if (processed !== original) processed.recycle()
    }

    private fun isOnCarDisplay(): Boolean {
        if (Build.VERSION.SDK_INT < 30) return false
        val displayId = activity.display?.displayId ?: return false
        return displayId != Display.DEFAULT_DISPLAY
    }

    private companion object {
        // Nei log il CANCEL arriva 5–12 ms dopo il DOWN; margine ampio ma
        // lontano dalla durata di una pressione prolungata.
        const val MAX_CANCEL_DELAY_MS = 150L
    }
}
