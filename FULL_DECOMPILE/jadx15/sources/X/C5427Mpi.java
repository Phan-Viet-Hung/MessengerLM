package X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: X.Mpi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5427Mpi implements LineHeightSpan {
    public int A00;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        csz.A0i(fontMetricsInt);
        int i5 = fontMetricsInt.descent;
        int i6 = i5 - fontMetricsInt.ascent;
        if (i6 > 0) {
            float f = i5;
            int i7 = this.A00;
            int iA01 = 20T.A01((f * i7) / i6);
            fontMetricsInt.descent = iA01;
            fontMetricsInt.ascent = iA01 - i7;
        }
    }
}
