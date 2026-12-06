package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lod, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3163Lod extends 1NX {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public CallerContext A03;
    public ady A04;
    public EnumC4250MHz A05;
    public 1js A06;
    public 5nA A07;
    public 5nA A08;
    public 1Pz A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;

    public 1Jx render(2Gk r26) {
        1PS r3 = Fv3.A0N(r26);
        boolean zA0o = 002.A0o(this.A02.A03 ? 1 : 0);
        20X r5 = 1Rt.A02;
        1Rt r2 = 20Y.A0S(Fv4.A0S(r5, 2J6.A0A()), this.A0B);
        int i = this.A00;
        if (i != -1) {
            r2 = 20Y.A0J(r2, i);
        }
        1Rt r8 = 4bK.A02(r3, Fv6.A0X(2QR.A04(r2, L8W.A03(this, 108)), this.A0D ? 2J6.A0d(4) : ANS.A07()), this.A0C);
        2JS r13 = 2JS.A04;
        2JR r14 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        int iA03 = r3.A0E.A03(36.0f);
        Context context = r3.A0B;
        1js r0 = this.A06;
        if (r0 == null) {
            throw 001.A0P();
        }
        arrayListA0z.add(new 33t(2Jv.A01(20Y.A0C(r5, 0.0f)), iA03, Fv3.A01(context, r0), 0, 0));
        0V3 r1 = AbstractC5011MfK.A04;
        C1843LHw c1843LHw = new C1843LHw(r3);
        ady adyVar = this.A04;
        c1843LHw.A0X(adyVar);
        c1843LHw.A0Z((!zA0o || adyVar == ady.A1N) ? this.A05 : EnumC4250MHz.OUTLINE);
        c1843LHw.A0Y(EnumC4248MHx.SIZE_24);
        ((AbstractC1828LGu) c1843LHw).A00 = this.A01;
        c1843LHw.A0O(2ZX.A02);
        AbstractC5347Mmr.A0T(c1843LHw, 4);
        LH3.A09(this.A03, c1843LHw, arrayListA0z);
        1Jx r7 = new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
        1Pz r4 = this.A09;
        if (r4 != null) {
            r7.mHandle = r4;
        }
        AbstractC1820LGm abstractC1820LGmA0V = AbstractC4471MQw.A00(r3).A0V(r7);
        abstractC1820LGmA0V.A06 = this.A07;
        abstractC1820LGmA0V.A0A = this.A0A;
        AbstractC5347Mmr.A0Z(abstractC1820LGmA0V);
        LGO lgoA0E = AbstractC5347Mmr.A0E(r3);
        lgoA0E.A01 = EnumC4056MAb.CIRCULAR;
        abstractC1820LGmA0V.A0X(lgoA0E);
        abstractC1820LGmA0V.A09 = false;
        abstractC1820LGmA0V.A0D = "android.widget.Button";
        return abstractC1820LGmA0V.A0D(CallerContext.A08);
    }
}
