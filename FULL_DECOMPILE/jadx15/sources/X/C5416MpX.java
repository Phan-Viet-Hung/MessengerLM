package X;

import android.graphics.Paint;
import android.graphics.text.PositionedGlyphs;
import android.text.TextPaint;
import android.text.TextShaper;

/* JADX INFO: renamed from: X.MpX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5416MpX implements TextShaper.GlyphsConsumer {
    public final /* synthetic */ Paint.FontMetricsInt A00;
    public final /* synthetic */ Paint.FontMetricsInt A01;

    public C5416MpX(Paint.FontMetricsInt fontMetricsInt, Paint.FontMetricsInt fontMetricsInt2) {
        this.A01 = fontMetricsInt;
        this.A00 = fontMetricsInt2;
    }

    @Override // android.text.TextShaper.GlyphsConsumer
    public final void accept(int i, int i2, PositionedGlyphs positionedGlyphs, TextPaint textPaint) {
        csz.A0f(positionedGlyphs);
        csz.A0g(textPaint);
        Paint.FontMetricsInt fontMetricsInt = this.A01;
        textPaint.getFontMetricsInt(fontMetricsInt);
        fontMetricsInt.ascent = Math.min(fontMetricsInt.ascent, 20T.A01(positionedGlyphs.getAscent()));
        int iMax = Math.max(fontMetricsInt.descent, 20T.A01(positionedGlyphs.getDescent()));
        fontMetricsInt.descent = iMax;
        fontMetricsInt.top = Math.min(fontMetricsInt.top, fontMetricsInt.ascent);
        fontMetricsInt.bottom = Math.max(fontMetricsInt.bottom, iMax);
        C5426Mph.A00(fontMetricsInt, this.A00, textPaint);
    }
}
