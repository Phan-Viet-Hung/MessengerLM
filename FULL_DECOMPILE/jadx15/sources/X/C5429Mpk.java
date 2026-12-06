package X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: X.Mpk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5429Mpk implements LineHeightSpan {
    public int A00;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        Character chA04;
        csz.A0n(charSequence);
        csz.A0i(fontMetricsInt);
        if (i2 <= i || i2 >= charSequence.length() || (chA04 = 2aC.A04(charSequence, i2 - 1)) == null || chA04.charValue() != '\n') {
            return;
        }
        int i5 = fontMetricsInt.descent;
        int i6 = this.A00;
        fontMetricsInt.descent = i5 + i6;
        fontMetricsInt.bottom += i6;
    }
}
