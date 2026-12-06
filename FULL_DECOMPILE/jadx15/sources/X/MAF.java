package X;

import android.content.Context;
import android.text.TextPaint;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MAF extends AbstractC3868M1a {
    public int A00;
    public Context A01;
    public InterfaceC6707NSb A02;
    public M7W A03;

    /* JADX WARN: Multi-variable type inference failed */
    public void updateDrawState(TextPaint textPaint) {
        csz.A0q(textPaint, 0);
        super/*android.text.style.ClickableSpan*/.updateDrawState(textPaint);
        textPaint.linkColor = this.A00;
        textPaint.setUnderlineText(false);
    }
}
