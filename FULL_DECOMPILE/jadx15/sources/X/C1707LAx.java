package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LAx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1707LAx extends ClickableSpan {
    public final C3977M7a A00;
    public final /* synthetic */ N1U A01;

    public C1707LAx(N1U n1u, C3977M7a c3977M7a) {
        this.A01 = n1u;
        this.A00 = c3977M7a;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Iterator itA0i = Fv9.A0i(InterfaceC7008Nbd.class, this.A01.A01);
        while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7008Nbd.class, itA0i)) {
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0q(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setColor(this.A01.A00);
        textPaint.setUnderlineText(false);
    }
}
