package X;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;

/* JADX INFO: renamed from: X.Mk8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5229Mk8 {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public Float A06;

    private final float A00(float f) {
        Float fValueOf = Float.valueOf(f);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue < 0.0f || fFloatValue > AbstractC1600L6t.A01(this.A04)) {
            return 0.0f;
        }
        return fValueOf.floatValue();
    }

    public static final Paint A01(Paint paint, C5229Mk8 c5229Mk8, CharSequence charSequence, int i, int i2) {
        if ((charSequence instanceof Spanned) && i >= 0) {
            Spanned spanned = (Spanned) charSequence;
            if (i2 <= spanned.length() && i < i2) {
                float f = c5229Mk8.A00;
                if (Math.abs(f) <= Float.MAX_VALUE && f > 0.0f) {
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i, i2, MetricAffectingSpan.class);
                    csz.A0p(metricAffectingSpanArr);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (!(metricAffectingSpan instanceof ReplacementSpan) && spanned.getSpanStart(metricAffectingSpan) < i2 && spanned.getSpanEnd(metricAffectingSpan) > i) {
                            TextPaint textPaint = new TextPaint(paint);
                            if (paint instanceof TextPaint) {
                                textPaint.set((TextPaint) paint);
                            }
                            TextPaint textPaint2 = new TextPaint();
                            textPaint2.set(textPaint);
                            textPaint2.setTextSize(f);
                            for (MetricAffectingSpan metricAffectingSpan2 : metricAffectingSpanArr) {
                                if (!(metricAffectingSpan2 instanceof ReplacementSpan) && spanned.getSpanStart(metricAffectingSpan2) < i2 && spanned.getSpanEnd(metricAffectingSpan2) > i) {
                                    metricAffectingSpan2.updateMeasureState(textPaint);
                                    metricAffectingSpan2.updateMeasureState(textPaint2);
                                }
                            }
                            return (textPaint.getTextSize() == paint.getTextSize() && textPaint2.getTextSize() == f) ? textPaint : textPaint2;
                        }
                    }
                }
            }
        }
        return paint;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public static final RectF A02(Paint paint, C5229Mk8 c5229Mk8) {
        int i;
        float f;
        int i2 = c5229Mk8.A05;
        if (i2 > 0 && (i = c5229Mk8.A04) > 0) {
            float f2 = c5229Mk8.A01;
            if (Math.abs(f2) <= Float.MAX_VALUE && f2 > 0.0f && Math.abs(paint.getTextSize()) <= Float.MAX_VALUE && paint.getTextSize() > 0.0f) {
                float textSize = paint.getTextSize() / f2;
                float f3 = i2 * textSize;
                float f4 = i;
                float f5 = f4 * textSize;
                Float f6 = c5229Mk8.A06;
                if (f6 != null) {
                    float fFloatValue = f6.floatValue();
                    if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue < 0.0f || fFloatValue > f4) {
                        f = paint.getFontMetricsInt().bottom + (0.0f * textSize);
                    } else {
                        f = fFloatValue * textSize;
                    }
                } else {
                    f = paint.getFontMetricsInt().bottom + (0.0f * textSize);
                }
                if (Math.abs(f3) <= Float.MAX_VALUE && Math.abs(f5) <= Float.MAX_VALUE && Math.abs(f) <= Float.MAX_VALUE && f3 <= 2.1474836E9f && f5 <= 2.1474836E9f && f <= 2.1474836E9f) {
                    return new RectF(0.0f, f - f5, f3, f);
                }
            }
        }
        return AbstractC1600L6t.A0H();
    }

    public final int A03(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint paintA01 = A01(paint, this, charSequence, i, i2);
        RectF rectFA02 = A02(paintA01, this);
        if (rectFA02.isEmpty()) {
            return 0;
        }
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paintA01.getFontMetricsInt();
            float textSize = paintA01.getTextSize() / this.A01;
            int iFloor = (int) Math.floor(rectFA02.top + (A00(this.A03) * textSize));
            int iA05 = AbstractC1600L6t.A05(rectFA02.bottom - (A00(this.A02) * textSize));
            fontMetricsInt.ascent = Math.min(fontMetricsInt2.ascent, iFloor);
            fontMetricsInt.descent = Math.max(fontMetricsInt2.descent, iA05);
            fontMetricsInt.top = Math.min(fontMetricsInt2.top, iFloor);
            fontMetricsInt.bottom = Math.max(fontMetricsInt2.bottom, iA05);
        }
        return AbstractC1600L6t.A05(rectFA02.width());
    }
}
