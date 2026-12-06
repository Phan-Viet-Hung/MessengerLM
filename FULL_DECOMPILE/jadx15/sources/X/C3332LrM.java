package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LrM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3332LrM extends 1NX {
    public static final 2Qp A04 = Fv3.A0I(AbstractC1602L6v.A0T());
    public float A00;
    public CallerContext A01;
    public 1Jx A02;
    public String A03;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(2132514395, 0);
        try {
            2Vu r3 = C6567NMp.A03(r20, 0);
            r20.A09(2132514396, 0);
            int iA00 = AbstractC4939Me9.A00(r20, MGS.A0K);
            r20.A09(2132514397, 0);
            9A6 r9 = AbstractC1602L6v.A0g(r20, new NMB(iA00, 17), new Object[]{Integer.valueOf(iA00)});
            r20.A09(2132514398, 0);
            String str = this.A03;
            Sl8 sl8 = (LIB) C1664L9f.A01(r20, r3, this, new Object[]{str}, 102);
            r20.A07();
            r20.A09(2132514399, 0);
            Fqo fqo = (Fqo) L7G.A01(r20, this, new Object[]{str}, 87);
            r20.A07();
            if (fqo == null || csz.areEqual(r3.getValue(), str)) {
                return this.A02;
            }
            2JS r13 = 2JS.A04;
            2JR r14 = 2JR.A03;
            1Rt r2 = 2QL.A0Q(1Rt.A02, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            float f = this.A00;
            1Rt r10 = Fv3.A0V(20Y.A02(r9, Fv7.A0X(r2, f)));
            ArrayList arrayListA0z = 001.A0z();
            8f2 r1 = Fv3.A0G(r20);
            r1.A27(fqo);
            r1.A26(A04);
            Fv6.A1B(r1, this.A01, f);
            r1.A25(sl8);
            ANS.A1B(r1, arrayListA0z);
            return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
