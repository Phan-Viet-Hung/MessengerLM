package X;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBA extends MetricAffectingSpan {
    public final /* synthetic */ int A00;

    public LBA(int i) {
        this.A00 = i;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        textPaint.baselineShift -= this.A00;
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        csz.A0n(textPaint);
        textPaint.baselineShift -= this.A00;
    }
}
