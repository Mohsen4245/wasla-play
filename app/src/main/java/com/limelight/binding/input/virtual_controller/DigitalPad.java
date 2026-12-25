/**
 * Created by Karim Mreisi.
 */

package com.limelight.binding.input.virtual_controller;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;

import java.util.ArrayList;
import java.util.List;

public class DigitalPad extends VirtualControllerElement {
    public final static int DIGITAL_PAD_DIRECTION_NO_DIRECTION = 0;
    int direction = DIGITAL_PAD_DIRECTION_NO_DIRECTION;
    public final static int DIGITAL_PAD_DIRECTION_LEFT = 1;
    public final static int DIGITAL_PAD_DIRECTION_UP = 2;
    public final static int DIGITAL_PAD_DIRECTION_RIGHT = 4;
    public final static int DIGITAL_PAD_DIRECTION_DOWN = 8;
    List<DigitalPadListener> listeners = new ArrayList<>();

    private static final int DPAD_MARGIN = 5;

    private final Paint paint = new Paint();

    public DigitalPad(VirtualController controller, Context context) {
        super(controller, context, EID_DPAD);
    }

    public void addDigitalPadListener(DigitalPadListener listener) {
        listeners.add(listener);
    }

    @Override
    protected void onElementDraw(Canvas canvas) {
        canvas.drawColor(Color.TRANSPARENT);
        paint.setStyle(Paint.Style.FILL);
        float w = getWidth(), h = getHeight(), round = w * 0.06f;
        arm(canvas, DIGITAL_PAD_DIRECTION_LEFT, 2, h * .34f, w * .36f, h * .66f, round);
        arm(canvas, DIGITAL_PAD_DIRECTION_RIGHT, w * .64f, h * .34f, w - 2, h * .66f, round);
        arm(canvas, DIGITAL_PAD_DIRECTION_UP, w * .34f, 2, w * .66f, h * .36f, round);
        arm(canvas, DIGITAL_PAD_DIRECTION_DOWN, w * .34f, h * .64f, w * .66f, h - 2, round);
        paint.setColor(Color.rgb(34, 37, 48));
        canvas.drawRect(w * .34f, h * .34f, w * .66f, h * .66f, paint);
    }

    private void arm(Canvas canvas, int flag, float l, float t, float r, float b, float round) {
        paint.setStyle(Paint.Style.FILL);
        paint.setColor((direction & flag) != 0 ? Color.rgb(30, 140, 110) : Color.rgb(34, 37, 48));
        canvas.drawRoundRect(new android.graphics.RectF(l, t, r, b), round, round, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        paint.setColor(getDefaultColor());
        canvas.drawRoundRect(new android.graphics.RectF(l, t, r, b), round, round, paint);
    }

    private void newDirectionCallback(int direction) {
        _DBG("direction: " + direction);

        // notify listeners
        for (DigitalPadListener listener : listeners) {
            listener.onDirectionChange(direction);
        }
    }

    @Override
    public boolean onElementTouchEvent(MotionEvent event) {
        // get masked (not specific to a pointer) action
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_MOVE: {
                direction = 0;

                if (event.getX() < getPercent(getWidth(), 33)) {
                    direction |= DIGITAL_PAD_DIRECTION_LEFT;
                }
                if (event.getX() > getPercent(getWidth(), 66)) {
                    direction |= DIGITAL_PAD_DIRECTION_RIGHT;
                }
                if (event.getY() > getPercent(getHeight(), 66)) {
                    direction |= DIGITAL_PAD_DIRECTION_DOWN;
                }
                if (event.getY() < getPercent(getHeight(), 33)) {
                    direction |= DIGITAL_PAD_DIRECTION_UP;
                }
                newDirectionCallback(direction);
                invalidate();

                return true;
            }
            case MotionEvent.ACTION_CANCEL:
            case MotionEvent.ACTION_UP: {
                direction = 0;
                newDirectionCallback(direction);
                invalidate();

                return true;
            }
            default: {
            }
        }

        return true;
    }

    public interface DigitalPadListener {
        void onDirectionChange(int direction);
    }
}
