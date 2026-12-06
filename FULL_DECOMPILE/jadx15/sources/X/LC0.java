package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LC0 extends FrameLayout {
    public static final int A0K = Color.argb(31, 0, 0, 0);
    public float A00;
    public float A01;
    public float A02;
    public AnimatorSet A03;
    public final Paint A04;
    public final TextView A05;
    public final float A06;
    public final float A07;
    public final float A08;
    public final float A09;
    public final float A0A;
    public final float A0B;
    public final float A0C;
    public final float A0D;
    public final float A0E;
    public final float A0F;
    public final float A0G;
    public final RectF A0H;
    public final RectF A0I;
    public final RectF A0J;

    public LC0(Context context) {
        super(context);
        TextView textView = new TextView(context);
        this.A05 = textView;
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        AbstractC1600L6t.A1K(paintA0F);
        this.A04 = paintA0F;
        this.A0H = AbstractC1600L6t.A0H();
        this.A0J = AbstractC1600L6t.A0H();
        this.A0I = AbstractC1600L6t.A0H();
        this.A09 = 14.0f * AbstractC1602L6v.A02(this);
        float fA02 = 18.0f * AbstractC1602L6v.A02(this);
        this.A07 = fA02;
        float fA03 = 4.0f * AbstractC1602L6v.A02(this);
        this.A06 = fA03;
        this.A0B = 16.0f * AbstractC1602L6v.A02(this);
        this.A0A = 12.0f * AbstractC1602L6v.A02(this);
        this.A08 = 7.0f * AbstractC1602L6v.A02(this);
        float fA04 = 2.0f * AbstractC1602L6v.A02(this);
        this.A0F = fA04;
        float fA05 = 8.0f * AbstractC1602L6v.A02(this);
        this.A0G = fA05;
        float fMax = Math.max(0.0f, fA05 - fA04);
        float fA06 = 6.0f * AbstractC1602L6v.A02(this);
        this.A0D = fA06;
        float fA07 = (6.0f * AbstractC1602L6v.A02(this)) + (2.0f * AbstractC1602L6v.A02(this));
        this.A0C = fA07;
        float f = fMax + fA06;
        this.A0E = f;
        this.A01 = 1.0f;
        this.A02 = 1.0f;
        this.A00 = 1.0f;
        setWillNotDraw(false);
        setLayerType(1, null);
        paintA0F.setShadowLayer(6.0f * AbstractC1602L6v.A02(this), 0.0f, 2.0f * AbstractC1602L6v.A02(this), A0K);
        textView.setSingleLine();
        textView.setTextSize(2, 2RK.A06.textSizeSp);
        textView.setTypeface(2RF.A03.A00(context));
        textView.setMaxWidth((int) (196.0f * AbstractC1602L6v.A02(this)));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388659);
        layoutParams.setMarginStart((int) (f + (12.0f * AbstractC1602L6v.A02(this))));
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) ((8.0f * AbstractC1602L6v.A02(this)) + fA06);
        layoutParams.setMarginEnd((int) (fA06 + (12.0f * AbstractC1602L6v.A02(this))));
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) (fA07 + fA02 + fA03 + (8.0f * AbstractC1602L6v.A02(this)));
        addView(textView, layoutParams);
    }

    private final void A00(Canvas canvas, RectF rectF, float f, float f2) {
        if (f <= 0.0f || rectF.isEmpty()) {
            return;
        }
        float f3 = (0.7f * f) + 0.3f;
        Paint paint = this.A04;
        paint.setAlpha((int) (f * 255.0f));
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        int iSave = canvas.save();
        canvas.scale(f3, f3, fCenterX, fCenterY);
        try {
            canvas.drawRoundRect(rectF, f2, f2, paint);
            canvas.restoreToCount(iSave);
            paint.setAlpha(255);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(694302216);
        AnimatorSet animatorSet = this.A03;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.A03 = null;
        super.onDetachedFromWindow();
        05s.A0C(-1217516664, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        super.onDraw(canvas);
        RectF rectF = this.A0I;
        A00(canvas, rectF, this.A01, rectF.height() / 2.0f);
        RectF rectF2 = this.A0J;
        A00(canvas, rectF2, this.A02, rectF2.height() / 2.0f);
        A00(canvas, this.A0H, this.A00, this.A09);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(-1365452985);
        super.onSizeChanged(i, i2, i3, i4);
        float f = (i2 - this.A07) - this.A0C;
        RectF rectF = this.A0H;
        float f2 = this.A0E;
        float f3 = this.A0D;
        rectF.set(f2, f3, i - f3, Math.max(f3, f - this.A06));
        RectF rectF2 = this.A0J;
        float f4 = f2 + this.A0F;
        rectF2.set(f4, f - (AbstractC1602L6v.A02(this) * 2.0f), f4 + this.A0B, (f - (2.0f * AbstractC1602L6v.A02(this))) + this.A0A);
        RectF rectF3 = this.A0I;
        float f5 = rectF2.left;
        float f6 = this.A0G;
        float fA02 = rectF2.bottom - (AbstractC1602L6v.A02(this) * 1.0f);
        float f7 = rectF2.left - f6;
        float f8 = this.A08;
        rectF3.set(f5 - f6, fA02, f7 + f8, (rectF2.bottom - (1.0f * AbstractC1602L6v.A02(this))) + f8);
        05s.A0C(-295012765, iA06);
    }
}
