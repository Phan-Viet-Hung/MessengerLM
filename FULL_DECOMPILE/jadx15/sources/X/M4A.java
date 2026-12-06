package X;

import android.graphics.Paint;
import android.text.Editable;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4A extends M4B implements LineHeightSpan {
    public final float A00;
    public final String A01;
    public final int A02;
    public final int A03;
    public final boolean A04;

    public M4A(Editable editable, DisplayMetrics displayMetrics, float f, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        int i7;
        String strA0C;
        StringBuilder sbA0q;
        super(editable, displayMetrics, i, i2, i3, i4);
        this.A03 = i5;
        this.A04 = z2;
        this.A02 = i6;
        if (!z || i == 0) {
            i7 = ((M4C) this).A01;
            strA0C = 0SF.A0C(i7, ".");
        } else {
            i7 = ((M4C) this).A01;
            if (i == 1) {
                int i8 = i7;
                sbA0q = 001.A0q();
                while (i8 > 0) {
                    int i9 = i8 - 1;
                    sbA0q.insert(0, (char) ((i9 % 26) + 97));
                    i8 = i9 / 26;
                }
            } else if (i7 > 0) {
                int[] iArr = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
                String[] strArr = {"m", "cm", "d", "cd", "c", "xc", "l", "xl", "x", "ix", "v", "iv", "i"};
                sbA0q = 001.A0q();
                int i10 = i7;
                int i11 = 0;
                while (true) {
                    if (i10 < iArr[i11]) {
                        i11++;
                        if (i11 >= 13) {
                            break;
                        }
                    } else {
                        sbA0q.append(strArr[i11]);
                        i10 -= iArr[i11];
                    }
                }
            } else {
                strA0C = "";
            }
            sbA0q.append('.');
            strA0C = sbA0q.toString();
        }
        this.A01 = strA0C;
        this.A00 = TypedValue.applyDimension(2, i7 >= 10 ? 2 : 8, displayMetrics);
        ((AbstractC5425Mpg) this).A00 = TypedValue.applyDimension(2, 28.0f, displayMetrics) * (1.0f + (i * f));
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        csz.A0n(charSequence);
        csz.A0i(fontMetricsInt);
        Spanned spanned = (Spanned) charSequence;
        spanned.getSpanStart(this);
        boolean zA1R = ANS.A1R(i2, spanned.getSpanEnd(this));
        if (this.A04) {
            int i6 = fontMetricsInt.descent;
            int i7 = fontMetricsInt.ascent;
            int i8 = i6 - i7;
            int i9 = this.A03;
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
                int i11 = this.A02;
                fontMetricsInt.descent = i5 + i11;
                fontMetricsInt.bottom += i11;
            }
        }
    }
}
