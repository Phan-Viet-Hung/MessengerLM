package X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3451LtH extends 1NX {
    public 7HZ A00;
    public FbUserSession A01;
    public 0MK A02;
    public 0MK A03;
    public MQP A04;
    public C2442Lc9 A05;
    public MY9 A06;
    public MigColorScheme A07;
    public Function0 A08;
    public boolean A09;
    public boolean A0A;

    public static final long A03(acI aci, C3451LtH c3451LtH, int i) {
        float fA01;
        float fA00;
        float fA03;
        double d;
        int iOrdinal = aci.ordinal();
        if (iOrdinal != 7) {
            if (iOrdinal == 9) {
                fA03 = (C3618Lvz.A03(c3451LtH.A05.A0B) + ANR.A01(2QH.A05)) * i;
                d = fA03;
            } else if (iOrdinal == 6) {
                fA00 = 150.0f;
                fA01 = 16.0f;
            } else if (iOrdinal != 4) {
                d = 0.0d;
            } else {
                fA01 = ANR.A01(2QH.A03) + 70.0f;
                fA00 = 2QH.A05.A00() * 2;
            }
            return Double.doubleToRawLongBits(d);
        }
        fA01 = ANR.A01(2QH.A03);
        fA00 = 240.0f;
        fA03 = fA01 + fA00;
        d = fA03;
        return Double.doubleToRawLongBits(d);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x020d  */
    /* JADX WARN: Code duplicated, block: B:50:0x021e  */
    /* JADX WARN: Code duplicated, block: B:53:0x024b  */
    /* JADX WARN: Code duplicated, block: B:55:0x025e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0265  */
    /* JADX WARN: Code duplicated, block: B:57:0x0268  */
    public 1Jx render(2Gk r63) {
        8zu r14;
        2Qk r2;
        boolean z;
        1i2 r4;
        Function1 function1A01;
        csz.A0q(r63, 0);
        r63.A09(1294979602, 0);
        try {
            Function1 function1A02 = C6610NOh.A02(r63, this, 134);
            20X r5 = 1Rt.A02;
            1Rt r52 = 20Y.A0S(Fv5.A0Q(Fv5.A0X(r5, this.A07), 100.0f), "ai_studio_list");
            ArrayList arrayListA0z = 001.A0z();
            7HZ r12 = this.A00;
            7HZ r8 = 7HZ.A0B;
            J5s iyU = null;
            if (r12 == r8 || r12 == 7HZ.A0d || r12 == 7HZ.A0Z) {
                1qU r3 = (1qU) 195.A02(114737);
                FbUserSession fbUserSession = this.A01;
                if (r3.A02(fbUserSession) && 18k.A1Y(1B2.A06(), 72339696083078848L)) {
                    if (this.A05.A0A) {
                        String strA0I = 2ZT.A0I(r63, 2132018648);
                        iyU = new IyU(2QR.A04(Fv4.A0V(r5, r63, 2132018648), function1A02), 20V.A03, new C5792Mvc(this, 0), this.A07, strA0I, (CharSequence) null, true);
                    }
                    1Rt r15 = 2H1.A0T(Fv5.A0U(r5, 54), Fv5.A0o());
                    2JS r20 = 2JS.A04;
                    ArrayList arrayListA0z2 = 001.A0z();
                    Fv6.A1a(new 2VP(fbUserSession, r5, (1qI) null, C5775MvL.A00, this.A07, (Integer) null, 2ZT.A0I(r63, MobileConfigUnsafeContext.A09(72339696083078848L) ? 2132018493 : 2132018717), (Function0) null, false), iyU, arrayListA0z2);
                    r14 = new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r20, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                } else {
                    C2442Lc9 c2442Lc9 = this.A05;
                    z = c2442Lc9.A0A;
                    if (z) {
                        int i = 4zs.A00;
                        JuE juEA0j = Fv8.A0j(r63, 2132018648);
                        juEA0j.A01(this.A07);
                        juEA0j.A02 = new C5792Mvc(this, 1);
                        iyU = juEA0j.A00();
                    }
                    if (this.A09) {
                        r4 = 1i2.A05;
                    } else if (r12 == r8) {
                        r4 = 1i2.A02;
                    } else if (18k.A1Y(18k.A0X(this.A01, 0), 72339696083078848L)) {
                        r4 = 1i2.A05;
                    } else {
                        r4 = 1i2.A03;
                    }
                    SxY sxYA04 = 8zu.A04(r63.A0D);
                    sxYA04.A28(this.A07);
                    sxYA04.A2F(false);
                    sxYA04.A29(r4);
                    sxYA04.A2H(false);
                    sxYA04.A2G(false);
                    sxYA04.A2C(c2442Lc9.A02);
                    sxYA04.A2A(new HLP(this.A04, 0));
                    sxYA04.A2B(iyU);
                    if (z) {
                        function1A01 = C6610NOh.A03(this, 133);
                    } else {
                        function1A01 = C6608NOf.A01(24);
                    }
                    sxYA04.A1T(ANR.A0T(function1A01));
                    r14 = sxYA04.A23();
                }
            } else {
                C2442Lc9 c2442Lc10 = this.A05;
                z = c2442Lc10.A0A;
                if (z) {
                    int i2 = 4zs.A00;
                    JuE juEA0j2 = Fv8.A0j(r63, 2132018648);
                    juEA0j2.A01(this.A07);
                    juEA0j2.A02 = new C5792Mvc(this, 1);
                    iyU = juEA0j2.A00();
                }
                if (this.A09) {
                    r4 = 1i2.A05;
                } else if (r12 == r8) {
                    r4 = 1i2.A02;
                } else if (18k.A1Y(18k.A0X(this.A01, 0), 72339696083078848L)) {
                    r4 = 1i2.A03;
                } else {
                    r4 = 1i2.A05;
                }
                SxY sxYA05 = 8zu.A04(r63.A0D);
                sxYA05.A28(this.A07);
                sxYA05.A2F(false);
                sxYA05.A29(r4);
                sxYA05.A2H(false);
                sxYA05.A2G(false);
                sxYA05.A2C(c2442Lc10.A02);
                sxYA05.A2A(new HLP(this.A04, 0));
                sxYA05.A2B(iyU);
                if (z) {
                    function1A01 = C6610NOh.A03(this, 133);
                } else {
                    function1A01 = C6608NOf.A01(24);
                }
                sxYA05.A1T(ANR.A0T(function1A01));
                r14 = sxYA05.A23();
            }
            arrayListA0z.add(r14);
            if (this.A05.A06) {
                arrayListA0z.add(new C3196LpA());
            }
            if (this.A05.A08) {
                MigColorScheme migColorScheme = this.A07;
                arrayListA0z.add(new 2Q9((1Jx) null, (1Jx) null, 2QL.A0Q(20Y.A0f(Fv5.A0X(r5, migColorScheme), true), (1S9) null, (Float) null, ANR.A0i(), (Float) null), (4Zh) null, new VD7(this, 0), (4Zi) null, (4Zj) null, new Pcc(this, 0), Jbo.A00(migColorScheme), (Float) null, (String) null, (Function0) null, 6, true, false, false, false, false));
            }
            FbUserSession fbUserSession2 = this.A01;
            1Rt r22 = 2H1.A03(r5, 100.0f);
            9Ua r16 = new 9Ua(0, C6557NMf.A02(this, 125));
            long jA07 = ANS.A07();
            1PS r10 = r63.A0D;
            04s r6 = r10.A03.A01;
            XTE xte = r6.A06;
            boolean z2 = r6.A0O;
            boolean z3 = r6.A0g;
            Integer num = 0Rv.A00;
            8ek r7 = Fv3.A0b(r10);
            SpannableString spannableString = this.A05.A00;
            if (spannableString == null || spannableString.length() == 0) {
                r2 = null;
            } else {
                2Qm r9 = 2Qk.A04(r7.A00, 0);
                r9.A2S(this.A07);
                r9.A0g(100.0f);
                r9.A0q(ANR.A01(2QH.A05));
                Fv5.A1K(r9, 2QH.A04);
                r9.A2T(spannableString);
                r9.A2D();
                r9.A24();
                r9.A26();
                r9.A0B();
                r2 = r9.A01;
            }
            8ek.A00(r2, r7);
            C2442Lc9 c2442Lc11 = this.A05;
            if (c2442Lc11.A09) {
                MQP mqp = this.A04;
                MigColorScheme migColorScheme2 = this.A07;
                Fv6.A1X(fbUserSession2, mqp, migColorScheme2);
                GI0 gi0 = new GI0();
                gi0.A00 = fbUserSession2;
                gi0.A01 = mqp;
                gi0.A02 = migColorScheme2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                8ek.A00(gi0, r7);
            }
            List list = c2442Lc11.A03;
            ArrayList arrayListA0z3 = 001.A0z();
            for (Object obj : list) {
                if (!((C2368Lar) obj).A01.isEmpty()) {
                    arrayListA0z3.add(obj);
                }
            }
            8ek.A05(r7, arrayListA0z3, C6608NOf.A01(23), L81.A0K(fbUserSession2, this, 1));
            arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r22, (2rI) null, (5pK) null, 9Pv.A0A(r10, xte, AbstractC1601L6u.A03(r10, 1, jA07), z2, z3), r7.A01, (62i) null, r16, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            C2442Lc9 c2442Lc12 = this.A05;
            if (c2442Lc12.A05) {
                Fzx fzxA04 = Fzw.A04(r10);
                fzxA04.A0E();
                fzxA04.A25(this.A07);
                if (c2442Lc12.A03.isEmpty()) {
                    int i3 = Fv5.A0A(r10).heightPixels;
                    fzxA04.A0L();
                    fzxA04.A1h(2J8.A09, i3 / 2);
                } else {
                    fzxA04.A1k(2ZX.A03);
                    fzxA04.A24(36.0f);
                    fzxA04.A0i(6.0f);
                }
                arrayListA0z.add(fzxA04.A23());
            }
            return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
