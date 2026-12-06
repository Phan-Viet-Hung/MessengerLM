package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.M4n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3923M4n extends N1W {
    public InterfaceC6707NSb A00;
    public C4713MaP A01;
    public C5309Mm7 A02;
    public boolean A03;

    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        C3982M7f c3982M7f = (C3982M7f) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0f(c3982M7f);
        if (i >= i2) {
            return;
        }
        if (!this.A03) {
            0V3 r0 = MW5.A02;
            InterfaceC6707NSb interfaceC6707NSb = this.A00;
            String str = c3982M7f.A01;
            MGZ mgzA00 = MGZ.A00(c3982M7f.A04);
            csz.A0n(interfaceC6707NSb);
            csz.A0o(str);
            if (str.length() != 0 && mgzA00 != MGZ.UNKNOWN) {
                if (18k.A1Y(1B2.A06(), 72342844292149967L)) {
                    try {
                        ((ebu) MW5.A02.getValue()).A02(interfaceC6707NSb, (MUJ) 1DJ.A06(interfaceC6707NSb, 131210), mgzA00, str);
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Throwable unused) {
                    }
                } else {
                    String strA15 = 0SF.A15(interfaceC6707NSb.DQF(), ":", mgzA00.value, ":", str);
                    if (MW5.A00.add(strA15)) {
                        1G9.A07(new NI0(interfaceC6707NSb, mgzA00, strA15, str, null), AbstractC1600L6t.A16(MW5.A01));
                    }
                }
            }
        }
        C3920M4k c3920M4k = new C3920M4k(this, c3982M7f, spannableStringBuilder.subSequence(i, i2).toString());
        int i6 = super.A00;
        spannableStringBuilder.setSpan(c3920M4k, i, i2, i3);
        AbstractC1601L6u.A1G(spannableStringBuilder, i6, i, i2, i3);
    }
}
