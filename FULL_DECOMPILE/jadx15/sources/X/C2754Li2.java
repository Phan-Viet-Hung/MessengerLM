package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Li2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2754Li2 extends 1NX {
    public C4335MLg A00;
    public MigColorScheme A01;
    public String A02;

    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x0184  */
    public 1Jx render(2Gk r61) {
        String strA0J;
        int i;
        int i2;
        20X r3;
        long jA0B;
        csz.A0q(r61, 0);
        3su r37 = 3su.A00;
        MC0 mc0 = this.A00.A00;
        r61.A09(-1876235063, 0);
        try {
            1PX r39 = (1PX) Hif.A03(r61, new Object[0], 159);
            r61.A07();
            r61.A09(-1876235062, 0);
            1PX r40 = (1PX) Hif.A03(r61, new Object[0], 158);
            r61.A07();
            r61.A09(-1876235061, 0);
            1PX r41 = (1PX) Hif.A03(r61, new Object[0], 161);
            r61.A07();
            r61.A09(-1876235060, 0);
            1PX r42 = (1PX) Hif.A03(r61, new Object[0], 162);
            r61.A07();
            r61.A09(-1876235059, 0);
            1PX r43 = (1PX) Hif.A03(r61, new Object[0], 160);
            r61.A07();
            r61.A09(-1876235058, 0);
            2np r44 = Fv3.A0Q(r61, new Hif(157));
            r61.A09(-1876235057, 0);
            boolean z = true;
            2Vw.A00(r61, new fcc(0, r37, r61, r39, r40, r41, r42, r43, r44, this, mc0), new Object[]{mc0});
            r61.A07();
            if (mc0 != MC0.REACTION_PRACTICE && mc0 != MC0.REACTION_FEEDBACK) {
                z = false;
            }
            if (mc0 == MC0.INTRO) {
                i = 2132020888;
            } else {
                if (!z) {
                    String str = this.A02;
                    if (QJX.A19(str)) {
                        i = 2132020893;
                    } else {
                        strA0J = 2ZT.A0J(r61, str, 2132020891);
                    }
                    2JS r49 = 2JS.A04;
                    if (18l.A09(r61.A0D.A0B).fontScale > 1.0f) {
                        r3 = 1Rt.A02;
                        i2 = 48;
                        jA0B = 2J6.A0D();
                    } else {
                        i2 = 48;
                        r3 = 1Rt.A02;
                        jA0B = 2J6.A0B();
                    }
                    1Rt r45 = 20Y.A0c(2H1.A0N(2H1.A0C(r3, jA0B), 4HX.A0R(12.0d)), false);
                    ArrayList arrayListA0z = 001.A0z();
                    long jA0d = 2J6.A0d(i2);
                    arrayListA0z.add(new 2IP(2H1.A0E(r3, jA0d), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    20V r19 = 20V.A0C;
                    2QF r17 = 2QF.A0B;
                    MigColorScheme migColorScheme = this.A01;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    Float fValueOf = Float.valueOf(1.0f);
                    arrayListA0z.add(new 2QO(alignment, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r3, (1S9) null, fValueOf, fValueOf, (Float) null), (2Qs) null, 2QN.A04, r17, (5Dq) null, r19, migColorScheme, (4Yd) null, (4Yc) null, strA0J, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    arrayListA0z.add(new 2IM(20Y.A0c(Fv4.A0S(r3, jA0d), false), (2JS) null, (2JR) null, new C6587NNk(0, r42, mc0, this, r41, r43, r40, r39, z)));
                    return new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                i = 2132020890;
            }
            strA0J = 2ZT.A0I(r61, i);
            2JS r410 = 2JS.A04;
            if (18l.A09(r61.A0D.A0B).fontScale > 1.0f) {
                r3 = 1Rt.A02;
                i2 = 48;
                jA0B = 2J6.A0D();
            } else {
                i2 = 48;
                r3 = 1Rt.A02;
                jA0B = 2J6.A0B();
            }
            1Rt r46 = 20Y.A0c(2H1.A0N(2H1.A0C(r3, jA0B), 4HX.A0R(12.0d)), false);
            ArrayList arrayListA0z2 = 001.A0z();
            long jA0d2 = 2J6.A0d(i2);
            arrayListA0z2.add(new 2IP(2H1.A0E(r3, jA0d2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            20V r110 = 20V.A0C;
            2QF r18 = 2QF.A0B;
            MigColorScheme migColorScheme2 = this.A01;
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            Float fValueOf2 = Float.valueOf(1.0f);
            arrayListA0z2.add(new 2QO(alignment2, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r3, (1S9) null, fValueOf2, fValueOf2, (Float) null), (2Qs) null, 2QN.A04, r18, (5Dq) null, r110, migColorScheme2, (4Yd) null, (4Yc) null, strA0J, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z2.add(new 2IM(20Y.A0c(Fv4.A0S(r3, jA0d2), false), (2JS) null, (2JR) null, new C6587NNk(0, r42, mc0, this, r41, r43, r40, r39, z)));
            return new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r410, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r61.A07();
            throw th;
        }
    }
}
