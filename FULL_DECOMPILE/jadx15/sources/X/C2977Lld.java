package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2977Lld extends 1NX {
    public 7HS A00;
    public String A01;
    public String A02;
    public Function0 A03;
    public boolean A04;

    public 1Jx render(2Gk r23) {
        csz.A0q(r23, 0);
        float fA02 = AbstractC5346Mmq.A02(r23, MGW.A1O);
        float fA00 = AbstractC1600L6t.A00(AbstractC5346Mmq.A02(r23, MGW.A1a), fA02);
        if (fA00 < 0.0f) {
            fA00 = 0.0f;
        }
        20X r10 = 1Rt.A02;
        1Rt r5 = 2Jv.A07(Fv3.A0U(20Y.A0O(2QL.A0Q(Fv7.A0X(r10, fA02), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), Fv7.A0w(fA00))), this.A01);
        2JS r16 = 2JS.A04;
        2JR r17 = 2JR.A03;
        1Rt r11 = Fv7.A0W(r10);
        ArrayList arrayListA0z = 001.A0z();
        7HS r9 = this.A00;
        boolean z = this.A04;
        Integer numA0N = AbstractC5346Mmq.A0N(r23, z ? MGY.A2b : MGY.A2p, this.A02);
        MGW mgw = MGW.A1R;
        AbstractC1601L6u.A1R(2Jv.A03(AbstractC5346Mmq.A0J(r23, AbstractC5346Mmq.A0I(r23, r10, mgw), mgw)), r9, numA0N, arrayListA0z);
        2JV r12 = new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z, false);
        return !z ? new 2JV(20Y.A0B(20Y.A0e(r5, false)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false) : AbstractC1600L6t.A0c(r12, r5, AbstractC4961MeV.A00(r23), C6612NOj.A03(this, 151), null);
    }
}
