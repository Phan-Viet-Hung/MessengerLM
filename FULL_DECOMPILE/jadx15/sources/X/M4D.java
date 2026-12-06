package X;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4D extends M48 implements LineHeightSpan {
    public final int A00;
    public final int A01;
    public final boolean A02;

    public M4D(DisplayMetrics displayMetrics, C4700Ma9 c4700Ma9, Integer num, float f, int i, int i2, int i3, int i4, int i5, boolean z) {
        super(displayMetrics, c4700Ma9, num, i, i3, i5);
        this.A01 = i2;
        this.A02 = z;
        this.A00 = i4;
        float fApplyDimension = TypedValue.applyDimension(2, 22.0f, displayMetrics) * (1.0f + (i * f));
        float f2 = ((M48) this).A01 + ((M48) this).A02;
        ((AbstractC5425Mpg) this).A00 = fApplyDimension < f2 ? f2 : fApplyDimension;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        csz.A0n(charSequence);
        csz.A0i(fontMetricsInt);
        Spanned spanned = (Spanned) charSequence;
        spanned.getSpanStart(this);
        boolean zA1R = ANS.A1R(i2, spanned.getSpanEnd(this));
        if (this.A02) {
            int i6 = fontMetricsInt.descent;
            int i7 = fontMetricsInt.ascent;
            int i8 = i6 - i7;
            int i9 = this.A01;
            if (i8 > i9) {
                float f = i9 / i8;
                fontMetricsInt.ascent = (int) (i7 * f);
                i5 = (int) (i6 * f);
                fontMetricsInt.descent = i5;
            } else {
                int i10 = (i9 - i8) / 2;
                i5 = i6 + i10;
                fontMetricsInt.descent = i5;
                fontMetricsInt.ascent = i7 - i10;
            }
            if (zA1R) {
                int i11 = this.A00;
                fontMetricsInt.descent = i5 + i11;
                fontMetricsInt.bottom += i11;
            }
        }
    }
}
