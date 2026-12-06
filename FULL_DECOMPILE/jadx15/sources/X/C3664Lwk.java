package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lwk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3664Lwk extends 579 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public 1Rt A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;

    public 2L5 A08(2Ks r17) {
        csz.A0q(r17, 0);
        int i = this.A02;
        if (i <= 0) {
            throw 001.A0N();
        }
        Object objA0y = AbstractC1601L6u.A0y(r17, AbstractC4595MVu.A01);
        if (objA0y == null) {
            throw 001.A0P();
        }
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) objA0y;
        r17.A08(-256914724);
        try {
            int iA00 = InterfaceC6749NTt.A00(r17, MCS.ACCENT, interfaceC6749NTt);
            r17.A08(-256914723);
            int iA01 = InterfaceC6749NTt.A00(r17, MCS.DIVIDER, interfaceC6749NTt);
            r17.A08(-256914722);
            int iA02 = InterfaceC6749NTt.A00(r17, MCS.SURFACE_PAGE, interfaceC6749NTt);
            int iFzs = r17.Fzs(2J6.A08());
            int iA03 = Fv4.A01(r17, 28);
            int iA04 = Fv4.A01(r17, 22);
            int iA05 = Fv4.A01(r17, 1);
            int i2 = this.A01;
            int i3 = this.A00;
            MQQ mqq = new MQQ();
            mqq.A01 = i2;
            mqq.A00 = i3;
            mqq.A02 = i;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1600L6t.A0Q(this.A04, new 1RY(2J6.A0d(200), 2J6.A0D()), AbstractC1602L6v.A0o(r17, AbstractC1603L6w.A0a(C5883Mx6.A00, false), new C6586NNj(this, mqq, iA00, iA01, iA02, iFzs, iA03, iA04, iA05)));
        } catch (Throwable th) {
            r17.A07();
            throw th;
        }
    }
}
