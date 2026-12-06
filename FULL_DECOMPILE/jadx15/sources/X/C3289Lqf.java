package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lqf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3289Lqf extends 1NX {
    public Float A00;
    public Integer A01;
    public String A02;

    public static final 2IP A03(Function1 function1) {
        2JR r9 = 2JR.A03;
        2JS r8 = 2JS.A04;
        1Rt r4 = Fv7.A0W(2QL.A0Q(2QL.A0C(AbstractC1600L6t.A0S(), Fv8.A0o()), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null));
        long jA0A = 2J6.A0A();
        1Rt r5 = 2H1.A0i(r4, 1S9.A06(jA0A), 1S9.A06(jA0A));
        1Rz r0 = Fv3.A0a();
        function1.invoke(r0);
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, r0.A00, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r11) throws 0Up {
        NNU fzE;
        csz.A0q(r11, 0);
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            fzE = new FzE(this.A02, 16);
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            Float f = this.A00;
            float fFloatValue = f != null ? f.floatValue() : 0.0f;
            float fA02 = AbstractC5346Mmq.A02(r11, MGW.A0J);
            float fA03 = AbstractC5346Mmq.A02(r11, MGW.A0K);
            fzE = new NNU(r11, this, fA02 + (4.0f * fA03), fFloatValue, fA02, fA03, ((360.0f * fFloatValue) / 100.0f) - 90.0f);
        }
        return A03(fzE);
    }
}
