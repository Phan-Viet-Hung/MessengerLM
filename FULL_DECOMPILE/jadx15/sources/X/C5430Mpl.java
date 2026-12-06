package X;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: X.Mpl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5430Mpl implements LineHeightSpan {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Integer A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iIntValue;
        csz.A0n(charSequence);
        csz.A0i(fontMetricsInt);
        if (this.A01 == Integer.MAX_VALUE || this.A03 == Integer.MAX_VALUE || this.A04 == Integer.MAX_VALUE || this.A02 == Integer.MAX_VALUE) {
            this.A01 = fontMetricsInt.ascent;
            this.A03 = fontMetricsInt.descent;
            this.A04 = fontMetricsInt.top;
            this.A02 = fontMetricsInt.bottom;
        }
        Spanned spanned = (Spanned) charSequence;
        int spanStart = spanned.getSpanStart(this);
        int spanEnd = spanned.getSpanEnd(this);
        boolean z = i <= spanStart;
        boolean zA1R = ANS.A1R(i2, spanEnd);
        if (this.A08 != null) {
            int i11 = 0;
            int i12 = (this.A0B || !z) ? 0 : this.A05;
            if (i2 < charSequence.length() && charSequence.charAt(i2 - 1) == '\n' && !this.A0A) {
                i11 = this.A00;
            }
            Integer num = this.A08;
            if (num == null || (iIntValue = num.intValue()) <= 0) {
                fontMetricsInt.ascent = this.A01 - i12;
                i10 = this.A03 + i11;
            } else {
                int i13 = this.A03;
                int i14 = this.A01;
                int i15 = (iIntValue - (i13 - i14)) / 2;
                fontMetricsInt.ascent = (int) ((i14 - (i12 + i15)) * 1.0f);
                i10 = (int) ((i13 + i15 + i11) * 1.0f);
            }
            fontMetricsInt.descent = i10;
            return;
        }
        if (z) {
            int i16 = fontMetricsInt.ascent;
            boolean z2 = this.A0B;
            if (z2) {
                i8 = this.A07;
            } else {
                i8 = this.A05;
                if (i8 == 0) {
                    i8 = this.A06;
                }
            }
            fontMetricsInt.ascent = i16 - i8;
            int i17 = fontMetricsInt.top;
            if (z2) {
                i9 = this.A07;
            } else {
                i9 = this.A05;
                if (i9 == 0) {
                    i9 = this.A06;
                }
            }
            fontMetricsInt.top = i17 - i9;
        } else {
            fontMetricsInt.ascent = this.A01;
            fontMetricsInt.descent = this.A03;
        }
        if (zA1R) {
            int i18 = fontMetricsInt.descent;
            boolean z3 = this.A09;
            if (z3) {
                i6 = this.A07;
            } else {
                i6 = this.A00;
                if (i6 == 0) {
                    i6 = this.A06;
                }
            }
            fontMetricsInt.descent = i18 + i6;
            int i19 = fontMetricsInt.bottom;
            if (z3) {
                i7 = this.A07;
            } else {
                i7 = this.A00;
                if (i7 == 0) {
                    i7 = this.A06;
                }
            }
            i5 = i19 + i7;
        } else {
            fontMetricsInt.descent = this.A03;
            i5 = this.A02;
        }
        fontMetricsInt.bottom = i5;
    }
}
