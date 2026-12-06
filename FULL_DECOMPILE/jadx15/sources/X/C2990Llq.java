package X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Llq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2990Llq extends 1NX {
    public 7HZ A00;
    public FbUserSession A01;
    public MQP A02;
    public Zxu A03;
    public MY9 A04;
    public MigColorScheme A05;

    /* JADX WARN: Code duplicated, block: B:11:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x0061  */
    /* JADX WARN: Code duplicated, block: B:17:0x00d6  */
    public 1Jx render(2Gk r32) {
        7FB r0;
        18w r4;
        2JV r1;
        csz.A0q(r32, 0);
        2JR r18 = 2JR.A08;
        20X r5 = 1Rt.A02;
        1Rt r2 = 2H1.A0U(2H1.A02(r5), Fv8.A0n());
        MY9 my9 = this.A04;
        1Rt r12 = 2H1.A0N(r2, my9 != null ? Fv8.A0o() : null);
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A01;
        Zxu zxu = this.A03;
        String str = zxu.A03;
        if (my9 == null) {
            2Qm r10 = 2Qk.A04(r32.A0D, 0);
            r10.A2S(this.A05);
            r10.A2T(str);
            r10.A2F();
            r10.A26();
            r10.A2J(1);
            r10.A0B();
            r0 = r10.A01;
            if (r0 != null) {
            }
            if (zxu.A06) {
                r4 = 18w.A00(100295);
                if (my9 != null) {
                    1Rt r20 = 2QR.A01(20Y.A0T(r5, new L89(fbUserSession, (0MK) r4, this, 22)), new L89(fbUserSession, (0MK) r4, this, 23));
                    ArrayList arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(new 7FB(2QL.A02(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), 2Qs.A07, 2ZT.A0I(r32, 2132018425), my9.A01, 0Rv.A0b, 1, true));
                    r1 = new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                } else {
                    2Qm r6 = 2Qk.A04(r32.A0D, 0);
                    r6.A2S(this.A05);
                    Fv4.A1T(r6, r32, 2132018425);
                    r6.A2F();
                    r6.A2J(1);
                    r6.A2L(Layout.Alignment.ALIGN_OPPOSITE);
                    r6.A0F();
                    r6.A24();
                    r6.A2Q(2QF.A09);
                    r6.A2N(new 2LP((1PS) null, (Function0) null, new L89(fbUserSession, (0MK) r4, this, 24)));
                    r6.A1L(new 2LP((1PS) null, (Function0) null, new L89(fbUserSession, (0MK) r4, this, 25)));
                    r6.A0B();
                    r1 = r6.A01;
                    if (r1 != null) {
                    }
                }
                arrayListA0z.add(r1);
            }
            return new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z, false);
        }
        r0 = new 7FB(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 2Qs.A08, str, my9.A02, my9.A00, 1, true);
        arrayListA0z.add(r0);
        if (zxu.A06) {
            r4 = 18w.A00(100295);
            if (my9 != null) {
                1Rt r21 = 2QR.A01(20Y.A0T(r5, new L89(fbUserSession, (0MK) r4, this, 22)), new L89(fbUserSession, (0MK) r4, this, 23));
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(new 7FB(2QL.A02(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), 2Qs.A07, 2ZT.A0I(r32, 2132018425), my9.A01, 0Rv.A0b, 1, true));
                r1 = new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            } else {
                2Qm r7 = 2Qk.A04(r32.A0D, 0);
                r7.A2S(this.A05);
                Fv4.A1T(r7, r32, 2132018425);
                r7.A2F();
                r7.A2J(1);
                r7.A2L(Layout.Alignment.ALIGN_OPPOSITE);
                r7.A0F();
                r7.A24();
                r7.A2Q(2QF.A09);
                r7.A2N(new 2LP((1PS) null, (Function0) null, new L89(fbUserSession, (0MK) r4, this, 24)));
                r7.A1L(new 2LP((1PS) null, (Function0) null, new L89(fbUserSession, (0MK) r4, this, 25)));
                r7.A0B();
                r1 = r7.A01;
                if (r1 != null) {
                }
            }
            arrayListA0z.add(r1);
        }
        return new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z, false);
    }
}
