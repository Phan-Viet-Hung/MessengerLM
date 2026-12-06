package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lvk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3603Lvk extends 1NX {
    public static final CallerContext A0J = CallerContext.A0A("AiBotPickerLargeHScrollItemComponent");
    public int A00;
    public int A01;
    public long A02;
    public Uri A03;
    public 5ve A04;
    public 7HZ A05;
    public MH9 A06;
    public FbUserSession A07;
    public 0MK A08;
    public MQP A09;
    public MigColorScheme A0A;
    public Integer A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public boolean A0I;

    public static final 2Qk A03(65P r3, C3603Lvk c3603Lvk) {
        String str = c3603Lvk.A0D;
        if (str == null) {
            return null;
        }
        2Qm r1 = AbstractC1604L6x.A0N(r3);
        r1.A2S(c3603Lvk.A0A);
        r1.A2T(str);
        r1.A0s(ANR.A01(2QH.A04));
        r1.A0r(ANR.A01(2QH.A07));
        r1.A29();
        r1.A2J(1);
        r1.A24();
        r1.A28();
        r1.A0B();
        return r1.A01;
    }

    public static final 2Qk A04(65P r1, C3603Lvk c3603Lvk, String str) {
        2Qm r2 = AbstractC1604L6x.A0N(r1);
        r2.A2S(c3603Lvk.A0A);
        r2.A2T(str);
        r2.A0s(ANR.A01(2QH.A04));
        r2.A0r(ANR.A01(2QH.A07));
        r2.A2B();
        r2.A2J(1);
        r2.A24();
        r2.A2Q(2QF.A0C);
        r2.A0B();
        return r2.A01;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0180  */
    public 1Jx render(2Gk r52) {
        2JV r0;
        2JV r1;
        String strA0I;
        csz.A0q(r52, 0);
        r52.A09(721116865, 0);
        try {
            2Vu r2 = Fv5.A0H(r52, C6557NMf.A02(this, 124));
            18w r9 = 18w.A00(100295);
            20X r5 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            Fzm fzmA04 = Fzl.A04(r52.A0D);
            Fzm.A06(fzmA04, this.A0A);
            fzmA04.A26(18.0f);
            1Rt r41 = 2QR.A07(C6616NOn.A00(Fv5.A0R(Fv4.A0P(2H1.A0L(r5, Fv8.A0n()), 260.0f), 240.0f), r9, this, 31), C6616NOn.A02(r9, this, 32), 0.0f, 0.0f);
            ArrayList arrayListA0z2 = 001.A0z();
            2Qp r12 = AbstractC1601L6u.A0L(2Qt.A01, new 2Qr(2Qp.A0i));
            8f2 r11 = AbstractC1601L6u.A0J(r52);
            r11.A24(this.A03);
            2ZX r10 = 2ZX.A02;
            r11.A1k(r10);
            r11.A0g(100.0f);
            r11.A0T(100.0f);
            r11.A26(r12);
            r11.A28(A0J);
            r11.A25(new LIB(r2, this, 0));
            Fv7.A1I(r11, arrayListA0z2);
            FbUserSession fbUserSession = this.A07;
            1Rt r31 = 20Y.A0G(2QL.A0U(2QL.A08(20Y.A0C(Fv5.A0R(2H1.A08(r5, 100.0f), 72.0f), 0.9f), Fv8.A0o()), r10), Fv7.A04(r2));
            1Rz r3 = Fv3.A0a();
            2Qm r4 = 2Qk.A04(r52.BMg(), 0);
            r4.A2S(this.A0A);
            2QH r17 = 2QH.A04;
            r4.A0s(ANR.A01(r17));
            2QH r16 = 2QH.A07;
            r4.A0r(ANR.A01(r16));
            r4.A2T(this.A0H);
            r4.A2B();
            r4.A2J(1);
            r4.A24();
            r4.A28();
            Fv5.A1W(r3, r4);
            if (this.A0I) {
                1Rt r20 = 2H1.A08(2QL.A0Q(r5, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 85.0f);
                ArrayList arrayListA0z3 = 001.A0z();
                2Qk r6 = A03(r52, this);
                if (r6 != null) {
                    arrayListA0z3.add(r6);
                }
                Fv7.A18(((1zx) this.A08.DRE()).A0B(1i4.A0x, this.A0A.DRq()), 2QL.A0J(Fv5.A0W(2QL.A02(r5), 2J6.A0Z()), 1S9.A07(r17), 1S9.A07(r16)), arrayListA0z3, true);
                r0 = new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            } else {
                r0 = A03(r52, this);
            }
            r3.A00(r0);
            String str = this.A0C;
            if (str != null) {
                String strA0J = 2ZT.A0J(r52, str, 2132018419);
                if (this.A04 == 5ve.A03) {
                    195.A02(98868);
                    if (18k.A1Y(18k.A0X(fbUserSession, 0), 72340035382874953L)) {
                        strA0I = 2ZT.A0I(r52, 2132018418);
                    } else {
                        strA0I = null;
                    }
                } else {
                    strA0I = null;
                }
                1Rt r21 = 2QL.A0Q(r5, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                1Rz r13 = Fv3.A0a();
                if (strA0I != null) {
                    r13.A00(A04(r52, this, strA0I));
                }
                r13.A00(A04(r52, this, strA0J));
                Integer num = this.A0B;
                if (num != null) {
                    r13.A00(A04(r52, this, 2ZT.A0J(r52, 0Ll.A00(18l.A0A(Fv3.A05(r52)), num, 1000, false, true, false), 2132039900)));
                }
                r1 = new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r13.A00, false);
            } else {
                r1 = null;
            }
            arrayListA0z2.add(new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r1, r3), false));
            Fzm.A02(fzmA04, new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z);
            return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r52.A07();
            throw th;
        }
    }
}
