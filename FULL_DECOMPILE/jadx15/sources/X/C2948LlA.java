package X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LlA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2948LlA extends 1NX {
    public int A00;
    public int A01;
    public ady A02;
    public 5nA A03;
    public boolean A04;

    public 1Jx render(2Gk r27) {
        Context context = Fv3.A0N(r27).A0B;
        1PS r5 = new 1PS(1k7.A02(context), (1uG) null, (1Pk) null);
        int iA01 = Fv3.A01(1k7.A02(context), this.A04 ? 1js.A0c : 1js.A2N);
        1Rt r0 = 2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), ANR.A0i(), (Float) null);
        long jA0J = 2J6.A0J();
        1Rt r16 = 20Y.A0G(20Y.A0c(Fv6.A0O(r0, jA0J), false), iA01);
        2JR r21 = 2JR.A03;
        2JS r19 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        C1829LGv c1829LGv = new C1829LGv(r5);
        c1829LGv.A00 = EnumC4090MBk.LEVEL_1;
        c1829LGv.A0B = true;
        c1829LGv.A0D = false;
        LI4 li4 = new LI4();
        li4.A02 = 2ZT.A0I(r27, this.A00);
        c1829LGv.A0W(new LI7(li4));
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        c5174MiEA00.A02(1js.A1h);
        c1829LGv.A0Z(c5174MiEA00);
        c1829LGv.A0U(4nZ.A00(context));
        LH3.A09(CallerContext.A08, c1829LGv, arrayListA0z);
        String strA0I = 2ZT.A0I(r27, this.A01);
        arrayListA0z.add(new FDSButton(this.A02, (C1836LHj) AbstractC1610L7d.A07(C1836LHj.A00, 1S9.A06(jA0J)), 0Rv.A0C, 0Rv.A00, 0Rv.A01, strA0I, C1612L7f.A03(this, 1), false, true, false));
        return new 2IP(r16, (1S9) null, (1S9) null, r19, r19, r21, (5tT) null, (String) null, arrayListA0z, false);
    }
}
