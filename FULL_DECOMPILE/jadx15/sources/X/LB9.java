package X;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LB9 extends MetricAffectingSpan {
    public float A00;
    public float A01;

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        textPaint.setTextSize(this.A01);
        textPaint.setLetterSpacing(this.A00);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        csz.A0n(textPaint);
        textPaint.setTextSize(this.A01);
        textPaint.setLetterSpacing(this.A00);
    }
}
