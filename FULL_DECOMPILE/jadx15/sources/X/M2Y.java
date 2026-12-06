package X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2Y extends SmX {
    public Typeface A00;
    public Integer A01;
    public Function1 A02;

    public void onClick(View view) {
        this.A02.invoke(new 1R7());
    }

    public void updateDrawState(TextPaint textPaint) {
        csz.A0q(textPaint, 0);
        textPaint.setUnderlineText(false);
        Integer num = this.A01;
        if (num != null) {
            textPaint.setColor(num.intValue());
        }
        textPaint.setTypeface(this.A00);
    }
}
