package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3323LrD extends 1NX {
    public 1QN A00;
    public Integer A01;
    public Function0 A02;
    public boolean A03;

    public C3323LrD() {
        1QN r1 = 1QN.A01;
        this.A01 = null;
        this.A02 = null;
        this.A03 = true;
        this.A00 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r40) {
        csz.A0q(r40, 0);
        Integer num = this.A01;
        CharSequence charSequenceA0I = 2ZT.A0I(r40, num != null ? num.intValue() : 2132029329);
        1QN r9 = this.A00;
        2JR r34 = r9.ordinal() == 0 ? 2JR.A06 : 2JR.A03;
        20X r8 = 1Rt.A02;
        long jA0F = 2J6.A0F();
        long jA09 = 2J6.A09();
        1Rt r28 = 2QL.A0Q(2H1.A0p(r8, 1S9.A06(jA09), 1S9.A06(jA09), 1S9.A06(jA0F)), (1S9) null, ANR.A0i(), 7Bs.A0d(), (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        if (this.A03) {
            charSequenceA0I = AbstractC5254Mkg.A01(r40, charSequenceA0I, C6615NOm.A04(C6612NOj.A03(r40, 163), this, 146));
        }
        csz.A0p(charSequenceA0I);
        arrayListA0z.add(new C3489Ltt(null, null, null, r9, null, 1RT.A03, MGY.A2d, MGV.A1K, C4035M9g.A00(2J6.A0S()), charSequenceA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r34, (5tT) null, (String) null, arrayListA0z, false);
    }
}
