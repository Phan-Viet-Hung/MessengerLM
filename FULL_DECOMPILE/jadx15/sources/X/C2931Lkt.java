package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lkt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2931Lkt extends 1NX {
    public 9S6 A00;
    public MYV A01;
    public C4355MMf A02;
    public MigColorScheme A03;
    public InterfaceC6707NSb A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r75) throws 0Up {
        csz.A0q(r75, 0);
        r75.A09(-883370342, 0);
        try {
            C4355MMf c4355MMf = this.A02;
            MIJ mij = (MIJ) 4a9.A01(r75, c4355MMf.A06);
            r75.A07();
            r75.A09(-883370341, 0);
            List listA13 = Fv7.A13(r75, C1617L7k.A04(this, 48), new Object[]{c4355MMf});
            r75.A09(-883370340, 0);
            List listA15 = Fv6.A15(r75, C1617L7k.A04(mij, 47), new Object[]{mij});
            20X r8 = 1Rt.A02;
            2QH r17 = 2QH.A03;
            1Rt r11 = 2H1.A0W(r8, 1S9.A07(r17));
            r75.A09(-883370339, 0);
            Function1 function1A02 = L8W.A02(r75, this, 50);
            1Rt r24 = 2H1.A00(r8);
            9S6 r0 = this.A00;
            long jA07 = ANS.A07();
            6C6 r19 = 8et.A0U;
            1PS r9 = r75.A0D;
            04s r4 = r9.A03.A01;
            boolean z = r4.A0O;
            XTE xte = r4.A06;
            boolean z2 = r4.A0g;
            Integer num = 0Rv.A00;
            C5727MuZ c5727MuZ = new C5727MuZ(r9);
            1S9 r5 = 1S9.A07(r17);
            2QH r16 = 2QH.A05;
            1Rt r6 = 2H1.A0m(r8, r5, 1S9.A07(r16));
            MigColorScheme migColorScheme = this.A03;
            1Rt r26 = 20Y.A0G(r6, migColorScheme.BZu(0Rv.A1G));
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new GYO((5nA) null, (5nA) null, 20Y.A0P(r8, 1S9.A07(r17), 1S9.A07(r16)), migColorScheme, (String) null, 2ZT.A0I(c5727MuZ, 2132024489), listA13, true));
            C5727MuZ.A00(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), c5727MuZ, "search", true, true);
            if (csz.areEqual(mij, C3838Lzc.A00)) {
                C5727MuZ.A00(new GWY((1Rt) null, 2HT.A02, migColorScheme, 2JR.A03, (Float) null), c5727MuZ, "loading", false, true);
            } else if (csz.areEqual(mij, C3837Lzb.A00)) {
                String strA0I = 2ZT.A0I(c5727MuZ, 2132021532);
                20V r54 = 20V.A0C;
                2QF r52 = 2QF.A0D;
                2Qs r50 = 2Qs.A02;
                1Rt r49 = Fv3.A0U(20Y.A0T(r11, function1A02));
                C5727MuZ.A00(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r49, r50, 2QN.A04, r52, (5Dq) null, r54, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false), c5727MuZ, "error", false, true);
            } else if (mij instanceof C3835LzZ) {
                if (listA15.isEmpty()) {
                    String strA0I2 = 2ZT.A0I(c5727MuZ, 2132040844);
                    20V r55 = 20V.A0C;
                    2QF r53 = 2QF.A0D;
                    2Qs r51 = 2Qs.A02;
                    C5727MuZ.A00(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r11, r51, 2QN.A04, r53, (5Dq) null, r55, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false), c5727MuZ, "empty", false, true);
                }
            } else if (!csz.areEqual(mij, C3836Lza.A00)) {
                throw 18k.A1A();
            }
            C5727MuZ.A02(c5727MuZ, QJb.A1O(QJb.A1a(listA15)), C6608NOf.A01(144), L7H.A02(this, 27));
            return new 8er(r19, (6CF) null, (5yA) null, r0, (2Cj) null, r24, (2rI) null, (5pK) null, 9Pv.A01(r9, xte, AbstractC1601L6u.A03(r9, 1, jA07), z, z2), c5727MuZ.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r75.A07();
            throw th;
        }
    }
}
