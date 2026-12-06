package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lfp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2618Lfp extends 1NX {
    public Function1 A00;

    public 1Jx render(2Gk r33) {
        csz.A0q(r33, 0);
        r33.A09(764549266, 0);
        try {
            69D r0 = 69D.A0Z;
            1PS r5 = r33.A0D;
            long jA0B = AbstractC5343Mmn.A0B(r0, r5, r33);
            20X r7 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            for (EnumC4136MDf enumC4136MDf : EnumC4136MDf.A00) {
                Integer num = 0Rv.A00;
                C5078Mgb c5078MgbA00 = C5078Mgb.A00(2ZT.A0I(r33, enumC4136MDf.labelResId), null, num);
                Integer num2 = 0Rv.A01;
                C6616NOn c6616NOnA02 = C6616NOn.A02(enumC4136MDf, this, 27);
                arrayListA0z.add(new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, null, c5078MgbA00, null, null, null, num, num2, num, num, num, c6616NOnA02, null, true));
            }
            2IP r6 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3195Lp9());
            1Rt r9 = Fv6.A0X(r7, jA0B);
            ArrayList arrayListA0z3 = 001.A0z();
            C1818LGk c1818LGk = new C1818LGk(r5);
            c1818LGk.A01 = ME3.A02;
            c1818LGk.A00 = MD5.A03;
            c1818LGk.A03 = 0Rv.A00;
            c1818LGk.A04 = 002.A0n(c1818LGk.A04 ? 1 : 0);
            c1818LGk.A0V(Fv4.A0Y(r6, ((LH3) c1818LGk).A02));
            c1818LGk.A01 = ME3.A05;
            c1818LGk.A02 = null;
            C1818LGk c1818LGkA0P = c1818LGk.A0P(null);
            c1818LGkA0P.A00 = MD5.A02;
            LH3.A09(AbstractC4570MUv.A00, c1818LGkA0P, arrayListA0z3);
            arrayListA0z2.add(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r33.A07();
            throw th;
        }
    }
}
