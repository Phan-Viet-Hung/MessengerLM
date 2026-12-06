package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3143LoJ extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;
    public boolean A0B;

    public 1Jx render(2Gk r42) {
        csz.A0q(r42, 0);
        r42.A09(-293645385, 0);
        try {
            Function1 function1A02 = C6610NOh.A02(r42, this, 161);
            r42.A09(-293645384, 0);
            2mN r5 = Fv3.A0X("TITLE_TRANSITION_KEY");
            float fA01 = Fv6.A01(r5, 2ae.A00);
            r5.A02(fA01);
            Fv3.A1F(new 1ja(), r5, 250);
            2mc.A00(r42, r5);
            r42.A07();
            boolean z = this.A0A;
            MigColorScheme migColorScheme = this.A01;
            int iBZv = z ? migColorScheme.BZv() : migColorScheme.B8t();
            int iDYZ = migColorScheme.DYZ();
            2JS r28 = 2JS.A04;
            20X r12 = 1Rt.A02;
            1Rt r23 = 2QR.A07(20Y.A0T(2H1.A0m(Fv5.A0R(20Y.A0G(r12, iBZv), 68.0f), Fv6.A0p(), Fv6.A0r()), function1A02), C6610NOh.A03(this, 160), fA01, fA01);
            ArrayList arrayListA0z = 001.A0z();
            2JR r18 = 2JR.A06;
            1Rt r6 = 2QL.A0Q(r12, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            1PS r4 = r42.A0D;
            1Rt r30 = 4bK.A01(r4, r6, "TITLE_TRANSITION_KEY");
            ArrayList arrayListA0z2 = 001.A0z();
            ArrayList arrayListA0z3 = 001.A0z();
            2Qm r8 = 2Qk.A04(r4, 0);
            r8.A2S(this.A01);
            r8.A2T(this.A02);
            r8.A29();
            2QF r7 = 2QF.A0C;
            r8.A2Q(r7);
            7Bt.A1M(r8, arrayListA0z3);
            ArrayList arrayListA10 = Fv5.A10(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2);
            2Qm r9 = 2Qk.A04(r4, 0);
            r9.A2S(this.A01);
            r9.A2T(this.A04);
            r9.A29();
            r9.A2Q(2QF.A0F);
            7Bt.A1M(r9, arrayListA10);
            arrayListA0z2.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA10, false));
            String str = this.A03;
            if (str.length() != 0) {
                ArrayList arrayListA0z4 = 001.A0z();
                2Qm r10 = 2Qk.A04(r4, 0);
                r10.A2S(this.A01);
                r10.A2T(str);
                r10.A2B();
                r10.A2Q(r7);
                7Bt.A1M(r10, arrayListA0z4);
                arrayListA0z2.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z4, false));
            }
            arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z2, false));
            FbUserSession fbUserSession = this.A00;
            arrayListA0z.add(new GXa(fbUserSession, this.A0B ? 1i4.A4h : 1i4.A4j, this.A06, 16.0f, 788529151, iDYZ));
            arrayListA0z.add(new GXa(fbUserSession, 1i4.A2I, this.A05, fA01, migColorScheme.BW2(), iDYZ));
            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r42.A07();
            throw th;
        }
    }
}
