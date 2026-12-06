package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: X.LAv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1705LAv extends ClickableSpan {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2683Lgt A01;

    public C1705LAv(C2683Lgt c2683Lgt, int i) {
        this.A01 = c2683Lgt;
        this.A00 = i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.A01.A01.invoke();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0q(textPaint, 0);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.A00);
        textPaint.setFakeBoldText(true);
    }
}
