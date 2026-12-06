package X;

import android.text.TextPaint;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2Z extends SmX {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2401LbO A01;
    public final /* synthetic */ Function1 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2Z(C2401LbO c2401LbO, String str, Function1 function1, int i) {
        super(str, (String) null);
        this.A02 = function1;
        this.A01 = c2401LbO;
        this.A00 = i;
    }

    public void onClick(View view) {
        this.A02.invoke(this.A01.A02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        super/*android.text.style.ClickableSpan*/.updateDrawState(textPaint);
        textPaint.setColor(this.A00);
        textPaint.setUnderlineText(true);
    }
}
