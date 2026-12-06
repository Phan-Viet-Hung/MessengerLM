package X;

import android.text.Spannable;
import android.text.style.ClickableSpan;

/* JADX INFO: renamed from: X.Mya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5973Mya implements AFV {
    public InterfaceC6708NSc A00;
    public Integer A01;

    public void ACG(Spannable spannable, int i, int i2, String str) {
        csz.A0q(str, 0);
        spannable.setSpan(new LBL(this.A00, this.A01, str, false, true), i, i2, 33);
    }

    public /* bridge */ /* synthetic */ ClickableSpan[] C4P(Spannable spannable, int i, int i2) {
        Object[] spans = spannable.getSpans(i, i2, LBL.class);
        csz.A0a(spans);
        return (ClickableSpan[]) spans;
    }
}
