package com.facebook.music.ui.musicshare;

import X.AbstractC1600L6t;
import X.csz;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ProgressCircle extends View {
    public float A00;
    public Paint A01;
    public RectF A02;

    public ProgressCircle(Context context) {
        super(context);
        A00();
    }

    private final void A00() {
        Resources resources = getResources();
        A01(resources.getDimension(2132410441), resources.getDimension(2132410407), -1);
    }

    public final void A01(float f, float f2, int i) {
        Paint paintA0E = AbstractC1600L6t.A0E();
        this.A01 = paintA0E;
        paintA0E.setAntiAlias(true);
        Paint paint = this.A01;
        csz.A0p(paint);
        AbstractC1600L6t.A1J(paint);
        Paint paint2 = this.A01;
        csz.A0p(paint2);
        paint2.setStrokeWidth(f);
        Paint paint3 = this.A01;
        csz.A0p(paint3);
        paint3.setColor(i);
        float f3 = f / 2.0f;
        float f4 = (f2 - (f * 2.0f)) + ((3.0f * f) / 2.0f);
        this.A02 = new RectF(f3, f3, f4, f4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0q(canvas, 0);
        super.onDraw(canvas);
        if (this.A00 != 360.0f) {
            RectF rectF = this.A02;
            csz.A0p(rectF);
            float f = this.A00;
            Paint paint = this.A01;
            csz.A0p(paint);
            canvas.drawArc(rectF, 270.0f, f, false, paint);
        }
    }

    public ProgressCircle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }

    public ProgressCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }
}
