package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3650LwW extends 579 {
    public 1Rt A00;
    public MigColorScheme A01;
    public CharSequence A02;
    public boolean A03;

    public 2L5 A08(2Ks r5) {
        csz.A0q(r5, 0);
        CharSequence charSequence = this.A02;
        csz.A0q(charSequence, 0);
        C5937Mxy c5937Mxy = new C5937Mxy();
        c5937Mxy.A00 = charSequence;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new 2L5(this.A00, new 1RD(c5937Mxy, AbstractC1602L6v.A0o(r5, AbstractC1603L6w.A0a(C5868Mwr.A00, false), C6614NOl.A03(this, 105))));
    }
}
