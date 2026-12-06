package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4862Mct {
    public static MMk A00(CallerContext callerContext, MXK mxk, C1822LGo c1822LGo, NS8 ns8, NS9 ns9, 1PS r21, Integer num) {
        C4839McW c4839McW = new C4839McW(r21.A0B);
        c4839McW.A03 = 0Rv.A0j;
        c4839McW.A04 = 0Rv.A0u;
        boolean z = false;
        boolean z2 = true;
        if (c1822LGo.A03 == null) {
            z2 = false;
            if (18k.A1Y(AbstractC1603L6w.A0S(), 72343312442341051L)) {
                z = true;
                c4839McW.A08 = true;
            }
        }
        2JR r12 = z ? 2JR.A03 : null;
        1Rt r6 = 2H1.A0m(1Rt.A02, Fv7.A0w(AbstractC4861Mcs.A00(69D.A0s, r21)), Fv7.A0w(AbstractC4861Mcs.A00(69D.A0t, r21)));
        ArrayList arrayListA0z = 001.A0z();
        c1822LGo.A01 = new C5619Msp(c4839McW);
        c1822LGo.A00 = new C5618Mso(c4839McW);
        LH3.A09(callerContext, c1822LGo, arrayListA0z);
        2JV r5 = new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r12, (5tT) null, (String) null, arrayListA0z, false);
        Integer num2 = mxk.A00;
        MMk mMk = new MMk();
        mMk.A04 = r21;
        mMk.A03 = r5;
        mMk.A0A = z2;
        mMk.A00 = c4839McW;
        mMk.A06 = num2;
        mMk.A08 = C6566NMo.A06(68);
        mMk.A07 = new N86(mMk);
        mMk.A01 = ns8;
        mMk.A02 = ns9;
        mMk.A05 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mMk;
    }

    public static MMk A01(CallerContext callerContext, MXK mxk, C1822LGo c1822LGo, NS9 ns9, 1PS r20) {
        C4839McW c4839McW = new C4839McW(r20.A0B);
        c4839McW.A03 = 0Rv.A0j;
        c4839McW.A04 = 0Rv.A0u;
        boolean z = false;
        boolean z2 = true;
        if (c1822LGo.A03 == null) {
            z2 = false;
            if (18k.A1Y(AbstractC1603L6w.A0S(), 72343312442341051L)) {
                z = true;
                c4839McW.A08 = true;
            }
        }
        2JR r12 = z ? 2JR.A03 : null;
        1Rt r6 = 2H1.A0m(1Rt.A02, Fv7.A0w(AbstractC4861Mcs.A00(69D.A0s, r20)), Fv7.A0w(AbstractC4861Mcs.A00(69D.A0t, r20)));
        ArrayList arrayListA0z = 001.A0z();
        c1822LGo.A01 = new C5619Msp(c4839McW);
        c1822LGo.A00 = new C5618Mso(c4839McW);
        LH3.A09(callerContext, c1822LGo, arrayListA0z);
        2JV r5 = new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r12, (5tT) null, (String) null, arrayListA0z, false);
        Integer num = mxk.A00;
        MMk mMk = new MMk();
        mMk.A04 = r20;
        mMk.A03 = r5;
        mMk.A0A = z2;
        mMk.A00 = c4839McW;
        mMk.A06 = num;
        mMk.A08 = C6566NMo.A06(68);
        mMk.A07 = new N86(mMk);
        mMk.A01 = null;
        mMk.A02 = ns9;
        mMk.A05 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mMk;
    }
}
