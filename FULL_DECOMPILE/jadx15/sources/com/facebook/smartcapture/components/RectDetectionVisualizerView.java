package com.facebook.smartcapture.components;

import X.05s;
import X.AbstractC1600L6t;
import X.N9D;
import X.csz;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RectDetectionVisualizerView extends View {
    public Handler A00;
    public int[] A01;
    public int[] A02;
    public final Paint A03;
    public final Path A04;
    public final Path A05;
    public final Paint A06;
    public final Paint A07;
    public final Runnable A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RectDetectionVisualizerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        csz.A0n(context);
        this.A04 = AbstractC1600L6t.A0G();
        this.A05 = AbstractC1600L6t.A0G();
        Paint paintA0E = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1K(paintA0E);
        A00(paintA0E);
        this.A07 = paintA0E;
        Paint paintA0E2 = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1J(paintA0E2);
        paintA0E2.setStrokeWidth(getResources().getDimension(2132410376));
        A00(paintA0E2);
        this.A06 = paintA0E2;
        Paint paintA0E3 = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1K(paintA0E3);
        A00(paintA0E3);
        this.A03 = paintA0E3;
        this.A08 = new N9D(this);
    }

    private final void A00(Paint paint) {
        paint.setColor(0);
        paint.setDither(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new CornerPathEffect(getResources().getDimension(2132410368)));
        paint.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-1497981615);
        super.onAttachedToWindow();
        Handler handler = new Handler();
        handler.post(this.A08);
        this.A00 = handler;
        05s.A0C(-428774044, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-237318060);
        super.onDetachedFromWindow();
        Handler handler = this.A00;
        if (handler != null) {
            handler.removeCallbacks(this.A08);
        }
        this.A00 = null;
        05s.A0C(-455829498, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        super.onDraw(canvas);
    }

    public final void setColor(int i, boolean z) {
        this.A02 = new int[]{Color.red(i), Color.green(i), Color.blue(i)};
        postInvalidate();
    }

    public final void setProgress(int i) {
        postInvalidate();
    }
}
