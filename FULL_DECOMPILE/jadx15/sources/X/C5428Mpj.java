package X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: X.Mpj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5428Mpj implements LineHeightSpan {
    public int A00;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        csz.A0n(charSequence);
        csz.A0i(fontMetricsInt);
        int i6 = fontMetricsInt.descent - fontMetricsInt.ascent;
        if ((i != 0 || i2 < charSequence.length()) && i6 < (i5 = this.A00)) {
            int i7 = fontMetricsInt.ascent - ((i5 - i6) / 2);
            fontMetricsInt.ascent = i7;
            int i8 = i5 + i7;
            fontMetricsInt.descent = i8;
            fontMetricsInt.top = Math.min(fontMetricsInt.top, i7);
            fontMetricsInt.bottom = Math.max(fontMetricsInt.bottom, i8);
        }
    }
}
