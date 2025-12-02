package com.example.a2048game;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/**
 * Vista personalizada para dibujar el tablero y manejar gestos.
 * Compatible con layouts XML.
 */
public class GameView extends View {
    private GameLogic logic;
    private Paint paint;
    private GestureDetector gestureDetector;

    // Constructor para uso desde XML
    public GameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    // Constructor para uso programático (opcional)
    public GameView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        logic = new GameLogic();
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        gestureDetector = new GestureDetector(context, new GestureListener());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = getWidth() / 4;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Tile tile = logic.getTile(i, j);

                // Fondo según el valor
                paint.setColor(tile.getColor());
                canvas.drawRect(j * size, i * size, (j + 1) * size, (i + 1) * size, paint);

                // Texto del número
                if (!tile.isEmpty()) {
                    paint.setColor(tile.getTextColor());
                    paint.setTextSize(60);
                    canvas.drawText(String.valueOf(tile.getValue()),
                            j * size + size / 2 - 30,
                            i * size + size / 2 + 20,
                            paint);
                }
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return gestureDetector.onTouchEvent(event);
    }

    /**
     * Clase interna para detectar gestos de swipe.
     */
    private class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private static final int SWIPE_THRESHOLD = 20;
        private static final int SWIPE_VELOCITY_THRESHOLD = 20;

        @Override
        public boolean onDown(MotionEvent e) {
            return true;
        }

        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2,
                               float velocityX, float velocityY) {
            float diffX = e2.getX() - e1.getX();
            float diffY = e2.getY() - e1.getY();

            if (Math.abs(diffX) > Math.abs(diffY)) {
                if (Math.abs(diffX) > SWIPE_THRESHOLD &&
                        Math.abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
                    if (diffX > 0) logic.moveRight();
                    else logic.moveLeft();
                }
            } else {
                if (Math.abs(diffY) > SWIPE_THRESHOLD &&
                        Math.abs(velocityY) > SWIPE_VELOCITY_THRESHOLD) {
                    if (diffY > 0) logic.moveDown();
                    else logic.moveUp();
                }
            }
            invalidate();
            return true;
        }
    }
}




