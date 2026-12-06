package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3016LmG extends 1NX {
    public L9P A00;
    public InterfaceC7002NbV A01;
    public CharSequence A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r12) throws 0Up {
        MC3 mc3;
        csz.A0q(r12, 0);
        InterfaceC7002NbV interfaceC7002NbV = this.A01;
        boolean z = interfaceC7002NbV instanceof C6032Mzg;
        NT1 nt1 = interfaceC7002NbV;
        if (z) {
            C6032Mzg c6032Mzg = (C6032Mzg) interfaceC7002NbV;
            nt1 = interfaceC7002NbV;
            if (c6032Mzg.A01 == null) {
                String strA0J = 2ZT.A0J(r12, this.A02, 2132039060);
                Integer num = c6032Mzg.A00;
                Function0 function0 = c6032Mzg.A02;
                csz.A0q(num, 0);
                C6032Mzg c6032Mzg2 = new C6032Mzg();
                c6032Mzg2.A00 = num;
                c6032Mzg2.A02 = function0;
                c6032Mzg2.A01 = strA0J;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                nt1 = c6032Mzg2;
            }
        }
        boolean z2 = this.A05;
        L7G l7gA03 = !z2 ? null : L7G.A03(this, 129);
        CharSequence charSequence = this.A02;
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0) {
            mc3 = MC3.Email;
        } else if (iIntValue == 1) {
            mc3 = MC3.Password;
        } else if (iIntValue == 2) {
            mc3 = MC3.Text;
        } else {
            if (iIntValue != 3) {
                throw 18k.A1A();
            }
            mc3 = MC3.Number;
        }
        C6051Mzz c6051Mzz = new C6051Mzz();
        c6051Mzz.A00 = 1;
        c6051Mzz.A01 = nt1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        L9P l9p = this.A00;
        Function0 function1 = this.A04;
        20X r2 = 1Rt.A02;
        csz.A0o(l9p);
        C3474Lte c3474Lte = new C3474Lte();
        c3474Lte.A08 = charSequence;
        c3474Lte.A02 = l9p;
        c3474Lte.A04 = c6051Mzz;
        c3474Lte.A07 = "";
        c3474Lte.A05 = mc3;
        c3474Lte.A03 = null;
        c3474Lte.A00 = null;
        c3474Lte.A0D = z2;
        c3474Lte.A0C = null;
        c3474Lte.A0A = function1;
        c3474Lte.A0B = null;
        c3474Lte.A09 = l7gA03;
        c3474Lte.A06 = null;
        c3474Lte.A01 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3474Lte;
    }
}
