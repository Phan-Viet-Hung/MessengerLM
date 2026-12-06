package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Llo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2988Llo extends 1NX {
    public CallerContext A00;
    public C5172MiB A01;
    public C4351MLy A02;
    public 2Ae A03;
    public String A04;
    public boolean A05;

    public 1Jx render(2Gk r41) {
        csz.A0q(r41, 0);
        r41.A09(-2004758334, 0);
        try {
            2Vu r11 = AbstractC1602L6v.A0X(r41, C6566NMo.A07(83));
            r41.A09(-2004758333, 0);
            2mN r1 = Fv3.A0X("selected-people");
            float fA01 = Fv6.A01(r1, 2ae.A00);
            r1.A02(fA01);
            2mc.A00(r41, r1);
            r41.A07();
            C5172MiB c5172MiB = this.A01;
            if (c5172MiB.A00() == 0) {
                return null;
            }
            20X r0 = 1Rt.A02;
            1PS r5 = r41.A0D;
            1Rt r30 = Fv6.A0S(20Y.A0S(4bK.A01(r5, r0, "selected-people"), "selected-people"), 2J6.A0V());
            ArrayList arrayListA0z = 001.A0z();
            C1814LGg c1814LGgA00 = AbstractC4458MQj.A00(r5);
            String str = this.A04;
            csz.A0n(str);
            c1814LGgA00.A03.A02 = str;
            c1814LGgA00.A09 = true;
            c1814LGgA00.A01 = MD1.A03;
            c1814LGgA00.A05 = false;
            2J8 r2 = 2J8.A09;
            boolean z = this.A05;
            if (!z) {
                fA01 = -8.0f;
            }
            c1814LGgA00.A0L(r2, fA01);
            c1814LGgA00.A0L(2J8.A03, 16.0f);
            if (z) {
                LGB lgb = new LGB(r5);
                String strA0M = AbstractC5347Mmr.A0M(lgb, 2132023769);
                if (strA0M == null) {
                    ((AbstractC5347Mmr) lgb).A00 = true;
                    strA0M = null;
                }
                lgb.A05 = strA0M;
                ((AbstractC1825LGr) lgb).A03 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 109));
                c1814LGgA00.A00 = MXR.A00(lgb);
            }
            CallerContext callerContext = this.A00;
            LH3.A09(callerContext, c1814LGgA00, arrayListA0z);
            2oG r6 = 2o6.A04(r5);
            C3812Lz9 c3812Lz9 = new C3812Lz9();
            c3812Lz9.A02 = this.A02;
            c3812Lz9.A01 = c5172MiB;
            c3812Lz9.A00 = callerContext;
            c3812Lz9.A03 = (2o2) r11.getValue();
            r6.A2A(c3812Lz9);
            r6.A2C(new 2oD((Vxs) null, (5AT) null, new 2oA(new 2Ar((04s) null, (4FR) null, (4Ed) null, 2As.A03, (Boolean) null, (Integer) null, 2.0f, 0, 0, 0, false, false, false, false, false, false, false), (60j) null, (Integer) null, false, false), 0, Integer.MIN_VALUE, false, false));
            r6.A24(new 6JU());
            2o6 r3 = r6.A01;
            1PW r4 = ((3DF) r6).A03;
            r3.A01 = r4.A03(16.0f);
            r6.A2B((2o2) r11.getValue());
            r3.A05 = r4.A03(16.0f);
            r3.A0W = false;
            arrayListA0z.add(r6.A23());
            return new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r41.A07();
            throw th;
        }
    }
}
