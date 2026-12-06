package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: X.LAz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class C1709LAz extends ClickableSpan {
    public final int A00;
    public final NSL A01;
    public final boolean A02;

    public C1709LAz(NSL nsl, int i, boolean z) {
        this.A00 = i;
        this.A02 = z;
        this.A01 = nsl;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        NSL nsl = this.A01;
        if (nsl != null) {
            nsl.ETK();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        super.updateDrawState(textPaint);
        textPaint.setColor(this.A00);
        textPaint.setUnderlineText(false);
        textPaint.setFakeBoldText(this.A02);
    }
}
