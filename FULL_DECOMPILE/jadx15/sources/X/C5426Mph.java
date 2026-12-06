package X;

import android.graphics.Paint;
import android.os.Build;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextShaper;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Mph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5426Mph implements LineHeightSpan.WithDensity {
    public static final void A00(Paint.FontMetricsInt fontMetricsInt, Paint.FontMetricsInt fontMetricsInt2, TextPaint textPaint) {
        int i = textPaint.baselineShift;
        if (i < 0) {
            fontMetricsInt.ascent += i;
            fontMetricsInt.top += i;
        } else {
            fontMetricsInt.descent += i;
            fontMetricsInt.bottom += i;
        }
        fontMetricsInt2.ascent = Math.min(fontMetricsInt2.ascent, fontMetricsInt.ascent);
        fontMetricsInt2.top = Math.min(fontMetricsInt2.top, fontMetricsInt.top);
        fontMetricsInt2.descent = Math.max(fontMetricsInt2.descent, fontMetricsInt.descent);
        fontMetricsInt2.bottom = Math.max(fontMetricsInt2.bottom, fontMetricsInt.bottom);
    }

    public static final void A01(Paint.FontMetricsInt fontMetricsInt, Spanned spanned, TextPaint textPaint, int i, int i2) {
        int iNextSpanTransition = i;
        Paint.FontMetricsInt fontMetricsInt2 = new Paint.FontMetricsInt();
        Paint.FontMetricsInt fontMetricsInt3 = new Paint.FontMetricsInt();
        int i3 = i2 - 1;
        if (spanned.charAt(i3) != '\n' || i2 - i <= 1 || spanned.nextSpanTransition(i2 - 2, i2, MetricAffectingSpan.class) == i3) {
            i3 = i2;
        }
        if (i3 > iNextSpanTransition) {
            TextShaper.shapeText(spanned, iNextSpanTransition, i3 - i, TextDirectionHeuristics.FIRSTSTRONG_LTR, textPaint, new C5416MpX(fontMetricsInt3, fontMetricsInt2));
        }
        TextPaint textPaint2 = new TextPaint();
        while (true) {
            int i4 = iNextSpanTransition;
            if (iNextSpanTransition >= i2) {
                fontMetricsInt.ascent = fontMetricsInt2.ascent;
                fontMetricsInt.descent = fontMetricsInt2.descent;
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.bottom = fontMetricsInt2.bottom;
                return;
            }
            iNextSpanTransition = spanned.nextSpanTransition(iNextSpanTransition, i2, MetricAffectingSpan.class);
            textPaint2.set(textPaint);
            textPaint2.baselineShift = 0;
            Object[] spans = spanned.getSpans(i4, iNextSpanTransition, MetricAffectingSpan.class);
            csz.A0a(spans);
            ReplacementSpan replacementSpan = null;
            for (MetricAffectingSpan metricAffectingSpan : (MetricAffectingSpan[]) spans) {
                if (spanned.getSpanStart(metricAffectingSpan) < iNextSpanTransition && spanned.getSpanEnd(metricAffectingSpan) > i4) {
                    if (metricAffectingSpan instanceof ReplacementSpan) {
                        replacementSpan = (ReplacementSpan) metricAffectingSpan;
                    } else {
                        metricAffectingSpan.updateMeasureState(textPaint2);
                    }
                }
            }
            textPaint2.getFontMetricsInt(fontMetricsInt3);
            if (replacementSpan != null) {
                replacementSpan.getSize(textPaint2, spanned, i4, iNextSpanTransition, fontMetricsInt3);
            }
            A00(fontMetricsInt3, fontMetricsInt2, textPaint2);
        }
    }

    public static final void A02(Spannable spannable, int i) {
        if (Build.VERSION.SDK_INT >= 31) {
            int iA0P = QJX.A0P(spannable, '\n', i - 1) + 1;
            int iA0O = QJX.A0O(spannable, '\n', i);
            int length = iA0O < 0 ? spannable.length() : iA0O + 1;
            LineHeightSpan[] lineHeightSpanArr = (LineHeightSpan[]) spannable.getSpans(iA0P, length, LineHeightSpan.class);
            csz.A0p(lineHeightSpanArr);
            for (LineHeightSpan lineHeightSpan : lineHeightSpanArr) {
                if (!(lineHeightSpan instanceof C5426Mph)) {
                    ArrayList arrayListA0z = 001.A0z();
                    for (LineHeightSpan lineHeightSpan2 : lineHeightSpanArr) {
                        if (lineHeightSpan2 instanceof C5426Mph) {
                            arrayListA0z.add(lineHeightSpan2);
                        }
                    }
                    Object objA0y = QJb.A0y(arrayListA0z);
                    int iMin = Math.min(i, objA0y != null ? spannable.getSpanStart(objA0y) : i);
                    if (objA0y == null) {
                        objA0y = new C5426Mph();
                    }
                    spannable.setSpan(objA0y, iMin, length, 16711713);
                    return;
                }
            }
        }
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
    }

    @Override // android.text.style.LineHeightSpan.WithDensity
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt, TextPaint textPaint) {
        csz.A0n(charSequence);
        csz.A0i(fontMetricsInt);
        csz.A0j(textPaint);
        if (Build.VERSION.SDK_INT >= 31 && (charSequence instanceof Spanned)) {
            Spanned spanned = (Spanned) charSequence;
            if (i > spanned.getSpanStart(this) && i < i2) {
                A01(fontMetricsInt, spanned, textPaint, i, i2);
            }
        }
    }
}
