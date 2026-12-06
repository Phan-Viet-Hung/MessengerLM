package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lt8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3442Lt8 extends 1NX {
    public final EnumC4249MHy A00;
    public final 1Rt A01;
    public final C4745Max A02;
    public final AbstractC4251MIa A03;
    public final CharSequence A04;
    public final Integer A05;
    public final Integer A06;
    public final Integer A07;
    public final Function0 A08;
    public final boolean A09;

    public C3442Lt8(EnumC4249MHy enumC4249MHy, 1Rt r2, C4745Max c4745Max, AbstractC4251MIa abstractC4251MIa, CharSequence charSequence, Integer num, Integer num2, Integer num3, Function0 function0, boolean z) {
        csz.A0n(charSequence);
        csz.A0o(num);
        this.A04 = charSequence;
        this.A05 = num;
        this.A06 = num2;
        this.A07 = num3;
        this.A00 = enumC4249MHy;
        this.A03 = abstractC4251MIa;
        this.A09 = z;
        this.A08 = function0;
        this.A02 = c4745Max;
        this.A01 = r2;
    }

    public 1Jx render(2Gk r12) {
        AbstractC4251MIa abstractC4251MIa = this.A03;
        boolean z = abstractC4251MIa instanceof M3M;
        CharSequence charSequence = z ? ((M3M) abstractC4251MIa).A00 : this.A04;
        CharSequence charSequence2 = this.A04;
        Integer num = this.A05;
        Integer num2 = this.A06;
        Integer num3 = this.A07;
        EnumC4249MHy enumC4249MHy = this.A00;
        C4745Max c4745Max = this.A02;
        HqD.A1P(num, num2, num3, enumC4249MHy);
        C6038Mzm c6038Mzm = new C6038Mzm();
        c6038Mzm.A02 = num;
        c6038Mzm.A03 = num2;
        c6038Mzm.A04 = num3;
        c6038Mzm.A00 = enumC4249MHy;
        c6038Mzm.A01 = c4745Max;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function0 = this.A08;
        boolean z2 = this.A09;
        20X r4 = this.A01;
        if (r4 == null) {
            r4 = 1Rt.A02;
        }
        return new C3535Lue(r4, c6038Mzm, charSequence2, charSequence, function0, z2, z);
    }
}
