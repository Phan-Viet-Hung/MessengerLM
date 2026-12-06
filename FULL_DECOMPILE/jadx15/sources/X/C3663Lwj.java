package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lwj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3663Lwj extends 579 {
    public C2415Lbc A00;
    public CharSequence A01;
    public CharSequence A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public 2L5 A08(2Ks r9) {
        csz.A0q(r9, 0);
        r9.A09(-869709402, 0);
        try {
            1js r0 = 1js.A2O;
            1PS r4 = ((2Gk) r9).A0D;
            int iA03 = AbstractC5343Mmn.A03(r0, r4, r9);
            r9.A09(-869709401, 0);
            int iA04 = AbstractC5343Mmn.A04(1js.A2Q, r4, r9);
            r9.A09(-869709400, 0);
            int iA05 = AbstractC5343Mmn.A04(1js.A2P, r4, r9);
            r9.A09(-869709399, 0);
            int iA06 = AbstractC5343Mmn.A04(1js.A2R, r4, r9);
            C2415Lbc c2415Lbc = this.A00;
            if (c2415Lbc == null) {
                c2415Lbc = new C2415Lbc();
                c2415Lbc.A02 = iA03;
                c2415Lbc.A03 = iA04;
                c2415Lbc.A00 = iA05;
                c2415Lbc.A01 = iA06;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            return AbstractC1600L6t.A0Q(null, new 1RZ(2J6.A0d(52), 2J6.A0K()), AbstractC1602L6v.A0o(r9, AbstractC1602L6v.A0p(VHU.A00, null, false), C6616NOn.A02(c2415Lbc, this, 16)));
        } catch (Throwable th) {
            r9.A07();
            throw th;
        }
    }
}
