package com.facebook.games.dmaconsent.optoutbottomsheet;

import X.001;
import X.0BZ;
import X.0MK;
import X.0Rv;
import X.0S4;
import X.0V3;
import X.0ry;
import X.18k;
import X.18v;
import X.1B2;
import X.1PS;
import X.1Pk;
import X.1Rt;
import X.1S9;
import X.1js;
import X.1uG;
import X.20X;
import X.2IP;
import X.2J6;
import X.2J8;
import X.2JR;
import X.2JS;
import X.2LP;
import X.2QL;
import X.5nA;
import X.5tT;
import X.7pk;
import X.AbstractC5011MfK;
import X.AbstractC5347Mmr;
import X.C1815LGh;
import X.C1829LGv;
import X.C1843LHw;
import X.C4562MUn;
import X.C5125MhP;
import X.C5170Mi9;
import X.C5584MsG;
import X.C6610NOh;
import X.EnumC4090MBk;
import X.EnumC4248MHx;
import X.Fv6;
import X.Fv7;
import X.HqE;
import X.LB0;
import X.LGL;
import X.LH3;
import X.LI4;
import X.LI5;
import X.LI7;
import X.LI8;
import X.MEC;
import X.Nc0;
import X.PVI;
import X.Yai;
import X.Yph;
import X.ady;
import X.csz;
import X.cue;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FBGamingDMAOptoutSheetActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final 7pk A04 = new PVI(this, 1);
    public final Yai A03 = new C5584MsG(this, 2);
    public final 0MK A01 = 18v.A00(147715);
    public final 5nA A05 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 118));
    public final 5nA A07 = new 2LP((1PS) null, (Function0) null, new Yph(this, 7));
    public final 5nA A08 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 119));
    public final 5nA A06 = new 2LP((1PS) null, (Function0) null, new cue(this, 44));
    public final CallerContext A02 = new CallerContext((ContextChain) null, "FBGamingDMAOptoutSheetActivity", "unknown", "unknown", "unknown", (Map) null);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) throws 0S4 {
        super.A36(bundle);
        this.A00 = HqE.A0C(this);
        1PS r5 = new 1PS(this, (1uG) null, (1Pk) null);
        LGL lgl = new LGL(r5);
        lgl.A0V(2132024275);
        MEC mec = MEC.A02;
        lgl.A05 = mec;
        lgl.A07 = this.A05;
        if (18k.A0n(this.A01) == 0ry.A05) {
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (18k.A1Y(1B2.A09(), 36316499698854483L)) {
                lgl = new LGL(r5);
                lgl.A0V(2132024279);
                lgl.A05 = mec;
                lgl.A07 = this.A07;
            } else {
                if (this.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                String strA01 = MobileConfigUnsafeContext.A01(1B2.A09(), 36879449652069379L);
                if (strA01 != null && strA01.length() != 0) {
                    lgl = new LGL(r5);
                    lgl.A0V(2132024280);
                    lgl.A05 = mec;
                    lgl.A07 = this.A08;
                }
            }
        }
        C5170Mi9 c5170Mi9A00 = C5125MhP.A00(r5);
        c5170Mi9A00.A02 = this;
        20X r10 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        long jA0c = 2J6.A0c(16.0f);
        1Rt r32 = Fv6.A0b(r10, 1S9.A06(jA0c), jA0c);
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r21 = 2QL.A0Q(Fv6.A0S(r10, jA0c), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        0V3 r0 = AbstractC5011MfK.A04;
        C1843LHw c1843LHw = new C1843LHw(r5);
        c1843LHw.A0X(ady.A0k);
        c1843LHw.A0V();
        c1843LHw.A0Y(EnumC4248MHx.SIZE_24);
        c1843LHw.A0a(1js.A01);
        CallerContext callerContext = this.A02;
        LH3.A09(callerContext, c1843LHw, arrayListA0z3);
        arrayListA0z2.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        C1829LGv c1829LGv = new C1829LGv(r5);
        EnumC4090MBk enumC4090MBk = EnumC4090MBk.LEVEL_2;
        c1829LGv.A00 = enumC4090MBk;
        LI5 li5 = new LI5();
        li5.A02 = r5.A0M(2132024278);
        c1829LGv.A0X(new LI8(li5));
        LH3.A08(c1829LGv).A0P(1.0f);
        LH3.A09(callerContext, c1829LGv, arrayListA0z2);
        C1829LGv c1829LGv2 = new C1829LGv(r5);
        c1829LGv2.A00 = enumC4090MBk;
        c1829LGv2.A0B = true;
        LI4 li4 = new LI4();
        String strA0M = r5.A0M(2132024276);
        String strA0M2 = r5.A0M(2132024275);
        0BZ r15 = Fv6.A0F(r5);
        r15.A02(strA0M);
        li4.A02 = Fv7.A0D(r15, new LB0(this, r5, 2), Nc0.A00(54), strA0M2, 33);
        c1829LGv2.A0W(new LI7(li4));
        LH3.A08(c1829LGv2).A0P(1.0f);
        AbstractC5347Mmr.A0U(c1829LGv2, ((LH3) c1829LGv2).A03, 2J8.A09, 16.0f);
        LH3.A09(callerContext, c1829LGv2, arrayListA0z2);
        1Rt r22 = Fv6.A0R(r10, jA0c);
        ArrayList arrayListA0z4 = 001.A0z();
        C1815LGh c1815LGh = new C1815LGh(r5);
        c1815LGh.A04 = C4562MUn.A00;
        c1815LGh.A07 = 0Rv.A00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1815LGh.A05 = lgl;
        LGL lgl2 = new LGL(r5);
        lgl2.A0V(2132024277);
        lgl2.A05 = MEC.A06;
        lgl2.A07 = this.A06;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1815LGh.A06 = lgl2;
        LH3.A09(callerContext, c1815LGh, arrayListA0z4);
        arrayListA0z2.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        c5170Mi9A00.A0F = new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        c5170Mi9A00.A07 = this.A04;
        c5170Mi9A00.A06 = this.A03;
        c5170Mi9A00.A02(callerContext).A04();
    }
}
