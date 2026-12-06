package X;

import android.text.TextPaint;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.M1c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3870M1c extends T2J {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Function0 A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3870M1c(int i, Function0 function0) {
        super((String) null, (String) null);
        this.A01 = function0;
        this.A00 = i;
    }

    public void onClick(View view) {
        this.A01.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateDrawState(TextPaint textPaint) {
        csz.A0q(textPaint, 0);
        super/*android.text.style.ClickableSpan*/.updateDrawState(textPaint);
        textPaint.setColor(this.A00);
        textPaint.setUnderlineText(false);
    }
}
