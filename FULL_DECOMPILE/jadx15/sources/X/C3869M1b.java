package X;

import android.text.TextPaint;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.M1b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3869M1b extends T2J {
    public Function0 A00;

    public void onClick(View view) {
        this.A00.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        super/*android.text.style.ClickableSpan*/.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
