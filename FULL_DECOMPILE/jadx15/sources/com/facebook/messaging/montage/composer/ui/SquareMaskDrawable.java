package com.facebook.messaging.montage.composer.ui;

import X.0Uz;
import X.0V3;
import X.20T;
import X.2WM;
import X.2Wr;
import X.7Bs;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.D2B;
import X.L75;
import X.csz;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SquareMaskDrawable extends FrameLayout {
    public 2Wr A00;
    public final 0V3 A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SquareMaskDrawable(Context context) {
        this(context, null, 0);
        csz.A0q(context, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        csz.A0q(canvas, 0);
        super.dispatchDraw(canvas);
        if (2WM.A03()) {
            2Wr r4 = this.A00;
            if (r4 == null) {
                r4 = ((D2B) this.A01.getValue()).A05(getWidth(), getHeight());
                Canvas canvas2 = new Canvas((Bitmap) r4.A09());
                RectF rectF = new RectF(0.0f, 0.0f, AbstractC1600L6t.A02(this), AbstractC1600L6t.A03(this));
                Paint paintA0F = AbstractC1600L6t.A0F(1);
                canvas2.drawRect(rectF, paintA0F);
                paintA0F.setColor(0);
                7Bs.A1B(paintA0F, PorterDuff.Mode.SRC_OUT);
                Paint paintA0F2 = AbstractC1600L6t.A0F(1);
                paintA0F2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 225.0f, new int[]{Color.argb(20T.A01(178.5f), 0, 0, 0), Color.argb(0, 0, 0, 0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                canvas2.drawRect(rectF, paintA0F2);
                float width = getWidth() / 2;
                float height = getHeight() / 2;
                float fA02 = AbstractC1600L6t.A02(this) * 0.73f;
                float f = fA02 / 2.0f;
                float f2 = width - f;
                float f3 = height - f;
                RectF rectF2 = new RectF(f2, f3, f2 + fA02, f3 + fA02);
                Paint paintA0F3 = AbstractC1600L6t.A0F(1);
                AbstractC1601L6u.A1A(Color.argb(20T.A01(127.5f), 0, 0, 0), paintA0F3);
                paintA0F3.setStrokeWidth(2.0f);
                float f4 = fA02 * 0.1f;
                canvas2.drawRoundRect(rectF2, f4, f4, paintA0F);
                canvas2.drawRoundRect(rectF2, f4, f4, paintA0F3);
                this.A00 = r4;
            }
            r4.A09();
            Paint paintA0A = AbstractC1601L6u.A0A();
            paintA0A.setColor(Color.argb(20T.A01(140.25f), 0, 0, 0));
            canvas.drawBitmap((Bitmap) r4.A09(), 0.0f, 0.0f, paintA0A);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A00 = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SquareMaskDrawable(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SquareMaskDrawable(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        csz.A0n(context);
        this.A01 = 0Uz.A01(L75.A04(49));
    }

    public /* synthetic */ SquareMaskDrawable(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
