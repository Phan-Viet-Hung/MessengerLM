package X;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MS3 {
    public static final C4319MKq A00(Typeface typeface, String str, float f, float f2, float f3, int i, int i2) {
        csz.A0q(str, 0);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(f3 * f2);
        textPaint.setTypeface(typeface);
        int i3 = (int) (168.0f * f);
        int iA05 = 0;
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i3 - i2).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(true).build();
        csz.A0a(staticLayoutBuild);
        5dB it = 1Zw.A0H(0, staticLayoutBuild.getLineCount()).iterator();
        if (it.hasNext()) {
            5dB r2 = it;
            float lineWidth = staticLayoutBuild.getLineWidth(r2.A00());
            while (it.hasNext()) {
                lineWidth = Math.max(lineWidth, staticLayoutBuild.getLineWidth(r2.A00()));
            }
            iA05 = AbstractC1600L6t.A05(Float.valueOf(lineWidth).floatValue());
        }
        int iA04 = 1Zw.A04(iA05 + i2, (int) (i * f), i3);
        int lineCount = staticLayoutBuild.getLineCount();
        float height = staticLayoutBuild.getHeight() / staticLayoutBuild.getLineCount();
        C4319MKq c4319MKq = new C4319MKq();
        c4319MKq.A02 = iA04;
        c4319MKq.A01 = lineCount;
        c4319MKq.A00 = height;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4319MKq;
    }
}
