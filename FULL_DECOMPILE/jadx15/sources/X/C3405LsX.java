package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LsX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3405LsX extends 1NX {
    public static final AU3 A07;
    public FbUserSession A00;
    public MigColorScheme A01;
    public MIS A02;
    public String A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;

    static {
        AU4 au4 = AU3.A00;
        long jA0E = 2J6.A0E();
        AU3 au3 = AU4.A00;
        A07 = new AU6(jA0E);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r72) throws 0Up {
        String str;
        int i;
        String strA0K;
        String str2;
        csz.A0q(r72, 0);
        Uvi uviA03 = Uvi.A03();
        MIS mis = this.A02;
        if (mis instanceof M1K) {
            str = ((M1K) mis).A01;
        } else if (mis instanceof M1L) {
            str = ((M1L) mis).A04;
        } else {
            if (!(mis instanceof M1J)) {
                throw 18k.A1A();
            }
            str = ((M1J) mis).A01;
        }
        String strA05 = uviA03.A05(str);
        if (this.A06) {
            csz.A0p(strA05);
            2JS r48 = 2JS.A04;
            20X r6 = 1Rt.A02;
            1Rt r5 = 2H1.A02(r6);
            long jA0J = 2J6.A0J();
            1Rt r44 = 2H1.A0m(r5, 1S9.A06(jA0J), 1S9.A06(jA0J));
            ArrayList arrayListA0z = 001.A0z();
            String str3 = this.A03;
            MIS mis2 = this.A02;
            if (mis2 instanceof M1K) {
                str2 = ((M1K) mis2).A02;
            } else if (mis2 instanceof M1L) {
                str2 = ((M1L) mis2).A05;
            } else {
                if (!(mis2 instanceof M1J)) {
                    throw 18k.A1A();
                }
                str2 = ((M1J) mis2).A02;
            }
            aca acaVar = aca.A02;
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A01;
            arrayListA0z.add(Us9.A01(fbUserSession, acaVar, migColorScheme, str3, strA05, str2, "close_friends_feed_close_friends_info"));
            String strA0J = 2ZT.A0J(r72, strA05, 2132020721);
            20V r24 = 20V.A02;
            2QF r22 = 2QF.A0D;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            1Rt r19 = ANS.A0P(r6, 2J6.A07());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            5dD r17 = 1VA.A03;
            2QN r21 = 2QN.A04;
            arrayListA0z.add(new 2QO(alignment, truncateAt, r17, (5nA) null, r19, (2Qs) null, r21, r22, (5Dq) null, r24, migColorScheme, (4Yd) null, (4Yc) null, strA0J, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(MRK.A00(r72, migColorScheme, mis2, this.A04, 16));
            if ((mis2 instanceof M1L) && this.A05 != null) {
                String strA0I = 2ZT.A0I(r72, 2132020787);
                20V r25 = 20V.A03;
                arrayListA0z.add(new 2QO(alignment, truncateAt, r17, (5nA) null, C6614NOl.A00(Fv6.A0N(AbstractC1603L6w.A0G(2H1.A02(r6)), 2J6.A0F()), this, 44), (2Qs) null, r21, 2QF.A09, (5Dq) null, r25, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            return new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r48, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        20X r10 = 1Rt.A02;
        1Rt r8 = 2H1.A02(r10);
        long jA0J2 = 2J6.A0J();
        1Rt r61 = 2H1.A0m(r8, 1S9.A06(jA0J2), 1S9.A06(jA0J2));
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0J2 = 2ZT.A0J(r72, strA05, 2132020729);
        20V r26 = 20V.A03;
        2QF r23 = 2QF.A0B;
        MigColorScheme migColorScheme2 = this.A01;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        5dD r18 = 1VA.A03;
        2QN r27 = 2QN.A04;
        arrayListA0z2.add(new 2QO(alignment2, truncateAt2, r18, (5nA) null, (1Rt) null, (2Qs) null, r27, r23, (5Dq) null, r26, migColorScheme2, (4Yd) null, (4Yc) null, strA0J2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        csz.A0p(strA05);
        2JS r49 = 2JS.A07;
        1Rt r3 = 2H1.A02(r10);
        long jA0E = 2J6.A0E();
        1Rt r45 = 20Y.A0d(20Y.A0L(20Y.A0G(2H1.A0W(ANS.A0P(r3, jA0E), Fv5.A0m()), migColorScheme2.BEe()), A07), true);
        ArrayList arrayListA0z3 = 001.A0z();
        arrayListA0z3.add(new Tk2(Fv6.A0Q(r10, jA0E), aca.A02, migColorScheme2, (Function0) null, 40, 40, false, false));
        1Rt r51 = 2QL.A0Q(r10, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
        ArrayList arrayListA0z4 = 001.A0z();
        String strA0I2 = 2ZT.A0I(r72, 2132020790);
        Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
        arrayListA0z4.add(new 2QO(alignment3, truncateAt2, r18, (5nA) null, (1Rt) null, (2Qs) null, r27, r23, (5Dq) null, r26, migColorScheme2, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        if (!(mis instanceof M1K)) {
            if (mis instanceof M1L) {
                strA0K = 2ZT.A0K(r72, new Object[]{strA05, strA05}, 2132020784);
            } else {
                if (!(mis instanceof M1J)) {
                    throw 18k.A1A();
                }
                i = 2132020788;
            }
            20V r28 = 20V.A04;
            arrayListA0z4.add(new 2QO(alignment3, truncateAt2, r18, (5nA) null, ANS.A0P(r10, 2J6.A08()), (2Qs) null, r27, 2QF.A0D, (5Dq) null, r28, migColorScheme2, (4Yd) null, (4Yc) null, strA0K, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z3.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z2.add(MRK.A00(r72, migColorScheme2, mis, this.A04, 8));
            if ((mis instanceof M1L) && this.A05 != null) {
                arrayListA0z2.add(new GYt(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 43)), ANS.A0P(2H1.A02(r10), 2J6.A0d(8)), 9A8.A03, 8fq.A02, migColorScheme2, 2ZT.A0I(r72, 2132020787), (CharSequence) null, true));
            }
            return new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        }
        i = 2132020789;
        strA0K = 2ZT.A0J(r72, strA05, i);
        20V r29 = 20V.A04;
        arrayListA0z4.add(new 2QO(alignment3, truncateAt2, r18, (5nA) null, ANS.A0P(r10, 2J6.A08()), (2Qs) null, r27, 2QF.A0D, (5Dq) null, r29, migColorScheme2, (4Yd) null, (4Yc) null, strA0K, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        arrayListA0z3.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z2.add(new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z2.add(MRK.A00(r72, migColorScheme2, mis, this.A04, 8));
        if (mis instanceof M1L) {
            arrayListA0z2.add(new GYt(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 43)), ANS.A0P(2H1.A02(r10), 2J6.A0d(8)), 9A8.A03, 8fq.A02, migColorScheme2, 2ZT.A0I(r72, 2132020787), (CharSequence) null, true));
        }
        return new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }
}
