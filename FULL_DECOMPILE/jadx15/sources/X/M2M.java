package X;

import com.facebook.common.callercontext.CallerContext;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2M extends 9Sz {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public M2M(Object obj, Object obj2, int i) {
        super(false);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public Class A02() {
        return 7tr.class;
    }

    public /* bridge */ /* synthetic */ void A03(VeL veL) {
        7tr r6 = (7tr) veL;
        if (this.$t != 0) {
            csz.A0n(r6);
            7u1 r1 = r6.A01;
            if (r1 == 7u1.A08) {
                4ax r3 = (4ax) ANS.A0j(this.A00);
                C3135LoB c3135LoB = (C3135LoB) this.A01;
                r3.A0P(c3135LoB.A00, 1, c3135LoB.A02.A09);
                return;
            } else {
                if (r1 == 7u1.A06) {
                    ((4ax) ANS.A0j(this.A00)).A0F(((C3135LoB) this.A01).A02.A09, 1);
                    return;
                }
                return;
            }
        }
        csz.A0n(r6);
        String str = r6.A02;
        Tip tip = (Tip) this.A01;
        CallerContext callerContext = Tip.A05;
        String str2 = tip.A03;
        csz.A0q(str2, 1);
        if ((str == null || str.equals(str2)) && r6.A01 == 7u1.A08) {
            Fv3.A1W(this.A00);
        }
    }
}
