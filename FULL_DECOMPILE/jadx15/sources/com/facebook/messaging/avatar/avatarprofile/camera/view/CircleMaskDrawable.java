package com.facebook.messaging.avatar.avatarprofile.camera.view;

import X.0V3;
import X.2WM;
import X.2Wr;
import X.7Bs;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.C6566NMo;
import X.D2B;
import X.csz;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CircleMaskDrawable extends FrameLayout {
    public 2Wr A00;
    public final float A01;
    public final 0V3 A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleMaskDrawable(Context context) {
        this(context, null, 0);
        csz.A0q(context, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        csz.A0q(canvas, 0);
        super.dispatchDraw(canvas);
        if (2WM.A03()) {
            2Wr r6 = this.A00;
            if (r6 == null) {
                r6 = ((D2B) this.A02.getValue()).A05(getWidth(), getHeight());
                Canvas canvas2 = new Canvas((Bitmap) r6.A09());
                RectF rectF = new RectF(0.0f, 0.0f, AbstractC1600L6t.A02(this), AbstractC1600L6t.A03(this));
                Paint paintA0A = AbstractC1601L6u.A0A();
                paintA0A.setColor(-16777216);
                paintA0A.setAlpha(128);
                canvas2.drawRect(rectF, paintA0A);
                paintA0A.setColor(0);
                7Bs.A1B(paintA0A, PorterDuff.Mode.SRC_OUT);
                canvas2.drawCircle(getWidth() / 2, getHeight() / 2, (Math.min(getWidth(), getHeight()) / 2) - this.A01, paintA0A);
                this.A00 = r6;
            }
            canvas.drawBitmap((Bitmap) r6.A09(), 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A00 = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleMaskDrawable(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleMaskDrawable(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        csz.A0n(context);
        this.A02 = C6566NMo.A06(136);
        this.A01 = TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics());
    }

    public /* synthetic */ CircleMaskDrawable(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
