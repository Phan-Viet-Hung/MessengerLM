package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LB2 extends ClickableSpan {
    public final /* synthetic */ long A00;
    public final /* synthetic */ LifecycleOwner A01;
    public final /* synthetic */ LDY A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Function1 A04;
    public final /* synthetic */ boolean A05;

    public LB2(LifecycleOwner lifecycleOwner, LDY ldy, String str, Function1 function1, long j, boolean z) {
        this.A02 = ldy;
        this.A00 = j;
        this.A01 = lifecycleOwner;
        this.A04 = function1;
        this.A05 = z;
        this.A03 = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        csz.A0q(view, 0);
        LDY ldy = this.A02;
        C2493Ld1 c2493Ld1 = ldy.A04;
        long j = this.A00;
        LifecycleOwner lifecycleOwner = this.A01;
        Function1 function1 = this.A04;
        boolean z = this.A05;
        LDY.A02(lifecycleOwner, null, c2493Ld1, ldy, null, null, null, 18l.A0f(), null, this.A03, function1, j, z, true, false);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0q(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        long j = LDY.A0w;
    }
}
