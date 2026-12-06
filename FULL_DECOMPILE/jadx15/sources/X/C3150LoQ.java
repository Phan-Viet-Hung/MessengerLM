package X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3150LoQ extends 1NX {
    public int A00;
    public 1Rt A01;
    public C2495Ld6 A02;
    public MigColorScheme A03;
    public C5158Mhx A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public boolean A0C;

    public 1Jx render(2Gk r59) {
        Integer num;
        fum fumVar;
        fum fumVar2;
        Function3 function3;
        2IP gue;
        csz.A0q(r59, 0);
        r59.A09(2020528417, 0);
        try {
            2mN r2 = Fv3.A0X("caption_transition_key");
            float fA01 = Fv6.A01(r2, 2ae.A00);
            2mc.A00(r59, r2);
            r59.A07();
            1Rt r48 = 2H1.A0U(this.A01, Fv5.A0s());
            ArrayList arrayListA0z = 001.A0z();
            r59.A08(2020528418);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r59, C6569NMr.A03(r59, this, 40), new Object[0]);
            20X r6 = 1Rt.A02;
            1Rt r8 = Fv6.A0W(AbstractC1604L6x.A0F(r59, 2QL.A0Q(20Y.A0d(2H1.A08(r6, 100.0f), true), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 2J6.A0E()), 2ZT.A04(r59));
            C2495Ld6 c2495Ld6 = this.A02;
            if (c2495Ld6 != null) {
                1Rt r21 = C6610NOh.A00(r8, this, 142);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new C3688Lx8(2QR.A02(2QR.A05(Fv5.A0Q(r6, 100.0f), C6610NOh.A03(this, 143), fA01), C6610NOh.A03(this, 144)), this.A04, this.A08, this.A07, this.A06, this.A05, 4));
                1Rt r15 = 2QL.A06(2H1.A08(r6, 100.0f));
                MigColorScheme migColorScheme = this.A03;
                String str = c2495Ld6.A0H;
                String str2 = c2495Ld6.A0A.A02;
                if (str2 == null) {
                    str2 = "";
                }
                int i = c2495Ld6.A01;
                boolean z = c2495Ld6.A0a;
                boolean z2 = c2495Ld6.A0b;
                boolean zA1T = 001.A1T(c2495Ld6.A0D);
                String str3 = c2495Ld6.A0K;
                csz.A0q(migColorScheme, 0);
                csz.A0q(str, 1);
                C3099Lnb c3099Lnb = new C3099Lnb();
                c3099Lnb.A02 = migColorScheme;
                c3099Lnb.A03 = str;
                c3099Lnb.A04 = str2;
                c3099Lnb.A00 = i;
                c3099Lnb.A07 = z;
                c3099Lnb.A08 = z2;
                c3099Lnb.A01 = r15;
                c3099Lnb.A06 = zA1T;
                c3099Lnb.A05 = str3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3099Lnb);
                num = null;
                fumVar = null;
                fumVar2 = null;
                function3 = null;
                gue = new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            } else {
                num = null;
                fumVar = null;
                fumVar2 = null;
                function3 = null;
                gue = new GUE(new 2IP(20Y.A02(gradientDrawableA09, Fv5.A0Q(r6, 100.0f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r8);
            }
            arrayListA0z.add(gue);
            r59.A08(2020528419);
            XLx xLx = (XLx) C6566NMo.A05(r59, new Object[0], 116);
            r59.A07();
            int iFzs = r59.Fzs(2J6.A0b(C3551Luu.A08));
            long jA07 = 2J6.A07();
            long jA06 = Fv5.A06((iFzs + r59.Fzs(jA07)) * this.A00);
            2JR r43 = 2JR.A03;
            1Rt r38 = 2H1.A0F(AbstractC1601L6u.A0U(r6, jA06), Fv5.A0o());
            ArrayList arrayListA0z3 = 001.A0z();
            if (this.A04.A04) {
                arrayListA0z3.add(AbstractC5327MmX.A00(r59, 4bK.A01(r59.A0D, Fv6.A0O(20Y.A0c(2H1.A08(r6, 100.0f), true), jA07), "caption_transition_key"), xLx, num, C6616NOn.A02(xLx, this, 35), fumVar, fumVar2, function3, 1, ANS.A07(), 2J6.A0b(28.0f), false, true, true, false, false, true));
            }
            arrayListA0z.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r43, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r48, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r59.A07();
            throw th;
        }
    }
}
