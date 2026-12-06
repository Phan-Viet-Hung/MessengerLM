package com.facebook.smartcapture.components;

import X.05s;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.L7F;
import X.Xfh;
import X.csz;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DottedAlignmentView extends View {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public ValueAnimator A05;
    public Bitmap A06;
    public float A07;
    public final float A08;
    public final float A09;
    public final float A0A;
    public final Paint A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DottedAlignmentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        csz.A0n(context);
        Paint paintA0A = AbstractC1601L6u.A0A();
        this.A0B = paintA0A;
        paintA0A.setColor(Xfh.A02(context, 2130971495));
        Resources resources = getResources();
        float dimension = resources.getDimension(2132410372);
        this.A09 = dimension;
        this.A0A = dimension / 2.0f;
        this.A08 = resources.getDimension(2132410368);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        super.onDraw(canvas);
        int height = (int) this.A07;
        int i = this.A04;
        for (int i2 = 0; i2 < i; i2++) {
            Paint paint = this.A0B;
            int i3 = this.A02;
            if (i3 <= i2) {
                i3 += this.A04;
            }
            int i4 = i3 - i2;
            paint.setAlpha(i4 >= this.A04 / 2 ? 127 : 255 - ((int) (i4 * this.A00)));
            Bitmap bitmap = this.A06;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, height, paint);
                height += bitmap.getHeight();
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(715410182);
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.A09;
        float f2 = this.A08;
        float f3 = f + (2.0f * f2);
        int i5 = (int) f3;
        int i6 = i / i5;
        this.A03 = i6;
        int i7 = i2 / i5;
        this.A04 = i7;
        float f4 = i7;
        this.A00 = 127.5f / (f4 / 2.0f);
        this.A01 = (i - (i6 * f3)) / 2.0f;
        this.A07 = (i2 - (f4 * f3)) / 2.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i5, Bitmap.Config.ARGB_8888);
        csz.A0a(bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        this.A06 = bitmapCreateBitmap;
        float f5 = this.A01 + f2;
        float f6 = this.A0A;
        float f7 = f5 + f6;
        float f8 = f2 + f6;
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        paintA0F.setColor(-1);
        int i8 = this.A03;
        for (int i9 = 0; i9 < i8; i9++) {
            canvas.drawCircle(f7, f8, f6, paintA0F);
            f7 += f3;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.setDuration(700L);
        valueAnimator.setValues(PropertyValuesHolder.ofInt("animation_property", 0, this.A04 + 1));
        L7F.A01(valueAnimator, this, 41);
        this.A05 = valueAnimator;
        05s.A0C(-2002386928, iA06);
    }
}
