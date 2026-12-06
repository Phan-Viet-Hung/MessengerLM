package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: renamed from: X.LAt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1703LAt extends ClickableSpan {
    public URLSpan A00;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        csz.A0n(view);
        this.A00.onClick(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        this.A00.updateDrawState(textPaint);
    }
}
