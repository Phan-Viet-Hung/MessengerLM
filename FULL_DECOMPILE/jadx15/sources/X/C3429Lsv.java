package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lsv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3429Lsv extends 1NX {
    public final adx A00;
    public final adx A01;
    public final EnumC4247MHw A02;
    public final EnumC4249MHy A03;
    public final 1Rt A04;
    public final Integer A05;
    public final String A06;
    public final Function0 A07;
    public final boolean A08;

    public C3429Lsv(adx adxVar, adx adxVar2, EnumC4247MHw enumC4247MHw, EnumC4249MHy enumC4249MHy, 1Rt r5, Integer num, String str, Function0 function0, boolean z) {
        18m.A1A(adxVar, enumC4249MHy, num);
        csz.A0j(str);
        this.A00 = adxVar;
        this.A03 = enumC4249MHy;
        this.A05 = num;
        this.A02 = enumC4247MHw;
        this.A01 = adxVar2;
        this.A08 = z;
        this.A06 = str;
        this.A07 = function0;
        this.A04 = r5;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r14) throws 0Up {
        20X r6;
        1Rt r1;
        3IL r11;
        csz.A0q(r14, 0);
        1Rt r2 = this.A04;
        long jA0M = 2J6.A0M();
        if (r2 != null) {
            r6 = 1Rt.A02;
            r1 = r2.A00(AbstractC1602L6v.A0c(r6, jA0M));
        } else {
            1Rt r3 = new 1Rt((1Rt) null, (1Rx) null);
            r6 = 1Rt.A02;
            r1 = r3.A00(AbstractC1602L6v.A0c(r6, jA0M));
        }
        boolean z = this.A08;
        1Rt r5 = r1.A00(20Y.A0e(r6, z)).A00(2Jv.A07(r6, this.A06)).A00(Fv3.A0U(r6));
        1Rt r12 = new 1Rt((1Rt) null, (1Rx) null).A00(20Y.A0C(r6, z ? 1.0f : 0.3f));
        Function0 function0 = this.A07;
        if (function0 == null || !z) {
            r12 = r5.A00(r12);
        }
        adx adxVar = this.A00;
        EnumC4249MHy enumC4249MHy = this.A03;
        EnumC4247MHw enumC4247MHw = this.A02;
        int iIntValue = this.A05.intValue();
        if (iIntValue == 0) {
            r11 = 3IL.A0T;
        } else if (iIntValue == 1) {
            r11 = 3IL.A0h;
        } else if (iIntValue == 2) {
            r11 = 3IL.A0O;
        } else if (iIntValue == 3) {
            r11 = 3IL.A0I;
        } else {
            if (iIntValue != 4) {
                throw 18k.A1A();
            }
            r11 = 3IL.A0U;
        }
        C3375Ls3 c3375Ls3 = new C3375Ls3(adxVar, this.A01, enumC4247MHw, enumC4249MHy, r11, r12);
        if (function0 == null || !z) {
            return c3375Ls3;
        }
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A0N;
        Integer num3 = 0Rv.A01;
        C3014LmE c3014LmE = new C3014LmE();
        c3014LmE.A00 = c3375Ls3;
        c3014LmE.A03 = num;
        c3014LmE.A04 = num2;
        c3014LmE.A02 = num3;
        c3014LmE.A05 = function0;
        c3014LmE.A01 = r5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3014LmE;
    }
}
