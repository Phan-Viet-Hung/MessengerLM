package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3120Lnw extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC6744NTn A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public 1Jx render(2Gk r50) {
        J5s j5sA00;
        20X r7 = Fv3.A0S(r50, 0);
        ArrayList arrayListA0z = 001.A0z();
        SxY sxYA04 = 8zu.A04(r50.A0D);
        boolean z = this.A04;
        sxYA04.A2C((z || !this.A09) ? "" : this.A03);
        MigColorScheme migColorScheme = this.A01;
        sxYA04.A28(migColorScheme);
        sxYA04.A29(this.A06 ? 1i2.A02 : 1i2.A03);
        sxYA04.A2F(false);
        sxYA04.A2G(true);
        if (this.A08) {
            if (z) {
                int i = 4zs.A00;
                String strA0I = 2ZT.A0I(r50, 2132033010);
                boolean z2 = this.A05;
                C6559NMh c6559NMhA02 = C6559NMh.A02(this, 29);
                j5sA00 = new M0E();
                j5sA00.A00 = strA0I;
                j5sA00.A02 = z2;
                j5sA00.A01 = c6559NMhA02;
            } else {
                boolean z3 = this.A07;
                int i2 = 4zs.A00;
                if (z3) {
                    FbUserSession fbUserSession = this.A00;
                    boolean z4 = this.A05;
                    C6559NMh c6559NMhA03 = C6559NMh.A02(this, 30);
                    csz.A0q(fbUserSession, 0);
                    csz.A0f(migColorScheme);
                    j5sA00 = new M0F();
                    j5sA00.A00 = fbUserSession;
                    j5sA00.A03 = z4;
                    j5sA00.A01 = migColorScheme;
                    j5sA00.A02 = c6559NMhA03;
                } else {
                    JuE juE = new JuE(2ZT.A0I(r50, 2132033010));
                    juE.A01(this.A01);
                    juE.A06 = this.A05;
                    juE.A02(2ZT.A0I(r50, 2132033010));
                    juE.A02 = new C5792Mvc(this, 13);
                    j5sA00 = juE.A00();
                }
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            j5sA00 = null;
        }
        sxYA04.A2B(j5sA00);
        sxYA04.A2A(new C5797Mvh(this, 5));
        arrayListA0z.add(sxYA04.A23());
        if (this.A09 && this.A04) {
            2JS r43 = 2JS.A04;
            2JR r44 = 2JR.A03;
            1Rt r38 = 20Y.A0b(Fv5.A0U(AbstractC1603L6w.A0N(2QL.A06(r7), 2J6.A0d(72), ANS.A07()), 56), false);
            ArrayList arrayListA0z2 = 001.A0z();
            String str = this.A03;
            MigColorScheme migColorScheme2 = this.A01;
            20V r18 = 20V.A0D;
            2QF r16 = 2QF.A0B;
            2Qs r14 = 2Qs.A02;
            arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2Jv.A0B(r7, true), r14, 2QN.A04, r16, (5Dq) null, r18, migColorScheme2, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, true, false));
            arrayListA0z.add(new 2JV(r38, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, r44, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
