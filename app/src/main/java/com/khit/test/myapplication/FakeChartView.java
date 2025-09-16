package com.khit.test.myapplication;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import java.util.Random;

public class FakeChartView extends View {
    private float[] dataPoints;
    private Paint linePaint, pointPaint, axisPaint;
    private Random random = new Random();

    public FakeChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
        generateRandomData();
    }

    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(0xFF816EFF);
        linePaint.setStrokeWidth(10f);

        pointPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        pointPaint.setColor(Color.WHITE);
        pointPaint.setStyle(Paint.Style.FILL);

        axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        axisPaint.setColor(0xFFC8BCFF);
        axisPaint.setStrokeWidth(4f);
    }

    private void generateRandomData() {
        // Generates 7 random values as fake weights
        dataPoints = new float[7];
        float base = 68 + random.nextFloat() * 5;
        for (int i = 0; i < 7; i++) {
            dataPoints[i] = base + i * 0.2f + (random.nextFloat() - 0.5f) * 1.4f;
        }
    }

    public void randomize() {
        generateRandomData();
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float padding = 50f;
        float w = getWidth() - 2 * padding;
        float h = getHeight() - 2 * padding;

        // Find min & max
        float min = dataPoints[0], max = dataPoints[0];
        for (float v : dataPoints) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        float range = (max - min == 0) ? 1 : (max - min);

        // Draw axis
        canvas.drawLine(padding, getHeight() - padding, getWidth() - padding, getHeight() - padding, axisPaint);

        // Draw lines and points
        float prevX = -1, prevY = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            float x = padding + (w * i) / (dataPoints.length - 1);
            float y = padding + h - ((dataPoints[i] - min) / range) * h;
            if (i > 0) {
                canvas.drawLine(prevX, prevY, x, y, linePaint);
            }
            canvas.drawCircle(x, y, 14f, pointPaint);
            prevX = x;
            prevY = y;
        }
    }
}