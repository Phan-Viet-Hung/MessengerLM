package X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: X.LrH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3327LrH extends 1NX {
    public static final 1js A04 = 1js.A09;
    public int A00;
    public FbUserSession A01;
    public 1js A02;
    public 7OI A03;

    public 1Jx render(2Gk r13) {
        boolean z;
        String strValueOf;
        4MF r1;
        4MH r0;
        csz.A0q(r13, 0);
        r13.A09(-583024733, 0);
        try {
            Unit unit = Unit.INSTANCE;
            NTF ntf = (NTF) L75.A02(r13, new Object[]{unit}, 127);
            r13.A07();
            190.A03(246089);
            r13.A09(-583024732, 0);
            2Vu r5 = Fv5.A0H(r13, C1664L9f.A03(ntf, this, 12));
            1PS r2 = r13.A0D;
            Context context = r2.A0B;
            r13.A09(-583024731, 0);
            if (Fv7.A04(r5) > Fv8.A03(r13, C1617L7k.A04(r13, 107), new Object[]{unit})) {
                z = true;
                strValueOf = "9+";
            } else {
                z = false;
                strValueOf = String.valueOf(Fv7.A04(r5));
            }
            82C r4 = new 82C(this.A01, context);
            r13.A09(-583024730, 0);
            7OI r7 = this.A03;
            M0L m0l = (M0L) 2Gp.A00(r13, C6571NMt.A02(r4, r5, this, 52), new Object[]{r7});
            r13.A07();
            r13.A09(-583024729, 0);
            2Vw.A00(r13, C6571NMt.A02(ntf, r5, this, 51), new Object[]{Integer.valueOf(this.A00), r7});
            r13.A07();
            r13.A09(-583024728, 0);
            C1664L9f.A04(r13, m0l, ntf, new Object[]{unit}, 11);
            r13.A07();
            int iA04 = Fv7.A04(r5);
            GFm gFmA04 = GcS.A04(r2);
            if (iA04 == 0) {
                gFmA04.A00.A05 = 7Bs.A0L(1Rt.A02, 001.A0z(), false).makeShallowCopy();
                r1 = 4MF.A01(r2);
                r0 = 4MH.A0t;
            } else {
                gFmA04.A00.A00 = Fv5.A01(this.A02, r2);
                1Rt r9 = 2QL.A06(Fv5.A0T(1Rt.A02, 100.0f));
                2JS r8 = 2JS.A04;
                2JR r10 = 2JR.A03;
                ArrayList arrayListA0z = 001.A0z();
                C1826LGs c1826LGs = new C1826LGs(r2);
                c1826LGs.A06 = strValueOf;
                C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGs, MEL.META4);
                C5224Mk3.A00(c5174MiEA0K, Fv5.A01(A04, r2));
                c5174MiEA0K.A04 = TextUtils.TruncateAt.END;
                c1826LGs.A04 = c5174MiEA0K.A01();
                LH3.A09(CallerContext.A08, c1826LGs, arrayListA0z);
                gFmA04.A00.A05 = Fv5.A0e(r9, r8, r10, arrayListA0z).makeShallowCopy();
                gFmA04.A0f(z ? 24.0f : 16.0f);
                gFmA04.A0S(16.0f);
                r1 = 4MF.A01(r2);
                r0 = 4MH.A02;
            }
            gFmA04.A00.A03 = ((3DF) gFmA04).A03.A03(r1.A08(r0));
            gFmA04.A02.set(0);
            return gFmA04.A23();
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }
}
