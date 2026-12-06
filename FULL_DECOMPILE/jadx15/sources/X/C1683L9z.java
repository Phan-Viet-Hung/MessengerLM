package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Deprecated;

/* JADX INFO: renamed from: X.L9z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1683L9z extends Drawable {
    public Paint A00;
    public MNE A01;
    public int[] A02;
    public int[] A03;
    public Float A04;
    public Integer A05;

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Object callback;
        float fIntValue;
        int iHeight;
        Integer num;
        Drawable drawable;
        Rect bounds;
        csz.A0n(canvas);
        Object callback2 = getCallback();
        Integer numValueOf = null;
        if (!(callback2 instanceof View)) {
            if (callback2 instanceof Drawable) {
                callback = ((Drawable) callback2).getCallback();
                if (callback instanceof View) {
                }
            }
            fIntValue = getBounds().top;
            if (numValueOf != null) {
                fIntValue -= numValueOf.intValue() - this.A01.A01;
            }
            if (numValueOf == null) {
                iHeight = getBounds().height();
            } else {
                iHeight = this.A01.A00;
            }
            if (csz.A17(this.A04, fIntValue) || (num = this.A05) == null || iHeight != num.intValue()) {
                this.A00.setShader(new LinearGradient(0.0f, fIntValue, 0.0f, fIntValue + iHeight, this.A02, (float[]) null, Shader.TileMode.CLAMP));
                this.A04 = Float.valueOf(fIntValue);
                this.A05 = Integer.valueOf(iHeight);
            }
            canvas.drawRect(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, this.A00);
        }
        callback = callback2;
        View view = (View) callback;
        if (view != null) {
            int[] iArr = this.A03;
            view.getLocationOnScreen(iArr);
            numValueOf = Integer.valueOf(iArr[1] + ((!(callback2 instanceof Drawable) || (drawable = (Drawable) callback2) == null || (bounds = drawable.getBounds()) == null) ? 0 : bounds.top) + getBounds().top);
        }
        fIntValue = getBounds().top;
        if (numValueOf != null) {
            fIntValue -= numValueOf.intValue() - this.A01.A01;
        }
        if (numValueOf == null) {
            iHeight = getBounds().height();
        } else {
            iHeight = this.A01.A00;
        }
        if (csz.A17(this.A04, fIntValue)) {
            this.A00.setShader(new LinearGradient(0.0f, fIntValue, 0.0f, fIntValue + iHeight, this.A02, (float[]) null, Shader.TileMode.CLAMP));
            this.A04 = Float.valueOf(fIntValue);
            this.A05 = Integer.valueOf(iHeight);
        } else {
            this.A00.setShader(new LinearGradient(0.0f, fIntValue, 0.0f, fIntValue + iHeight, this.A02, (float[]) null, Shader.TileMode.CLAMP));
            this.A04 = Float.valueOf(fIntValue);
            this.A05 = Integer.valueOf(iHeight);
        }
        canvas.drawRect(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, this.A00);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Drawable")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
    }
}
