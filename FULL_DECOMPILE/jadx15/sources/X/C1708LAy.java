package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: renamed from: X.LAy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1708LAy extends ClickableSpan {
    public final C3979M7c A00;
    public final /* synthetic */ N1V A01;

    public C1708LAy(N1V n1v, C3979M7c c3979M7c) {
        csz.A0o(c3979M7c);
        this.A01 = n1v;
        this.A00 = c3979M7c;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Iterator itA0i = Fv9.A0i(InterfaceC7011Nbg.class, this.A01.A01);
        while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7011Nbg.class, itA0i)) {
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
