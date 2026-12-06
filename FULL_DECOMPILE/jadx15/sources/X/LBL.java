package X;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBL extends URLSpan {
    public final InterfaceC6708NSc A00;
    public final Integer A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LBL(InterfaceC6708NSc interfaceC6708NSc, Integer num, String str, boolean z, boolean z2) {
        super(str);
        csz.A0n(str);
        this.A02 = str;
        this.A01 = num;
        this.A03 = z;
        this.A04 = z2;
        this.A00 = interfaceC6708NSc;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        csz.A0n(view);
        InterfaceC6708NSc interfaceC6708NSc = this.A00;
        if (interfaceC6708NSc != null) {
            interfaceC6708NSc.Elg(this.A02);
        } else {
            super.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        super.updateDrawState(textPaint);
        Integer num = this.A01;
        if (num != null) {
            textPaint.setColor(num.intValue());
            textPaint.setFakeBoldText(this.A03);
            textPaint.setUnderlineText(this.A04);
        }
    }
}
