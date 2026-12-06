package X;

import android.graphics.drawable.Drawable;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LqM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3270LqM extends 1NX {
    public float A00 = 1.0f;
    public long A01 = 0;
    public boolean A02 = true;

    public C3270LqM() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r53) {
        2mN r6;
        csz.A0q(r53, 0);
        r53.A09(1802042634, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r53, C6569NMr.A03(r53, this, 43), new Object[0]);
            1PS r9 = r53.A0D;
            boolean zA0q = 002.A0q(18l.A09(r9.A0B).getLayoutDirection(), 1);
            r53.A09(1802042635, 0);
            long j = this.A01;
            if (j > 0) {
                r6 = Fv3.A0X("swipe_nux_badge");
                r6.A04(2ae.A00);
                AbstractC1601L6u.A1S(r6, (int) j);
            } else {
                r6 = null;
            }
            2mc.A00(r53, r6);
            20X r3 = Fv3.A0R(r53);
            1Rt r0 = 4bK.A01(r9, 2H1.A0O(r3, Fv5.A0o()), "swipe_nux_badge");
            float f = this.A00;
            1Rt r34 = 20Y.A0C(r0, f);
            2JS r28 = 2JS.A04;
            2JR r40 = 2JR.A05;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r8 = 20Y.A0b(Fv4.A0M(8fw.A00(AbstractC1601L6u.A03(r9, 1, 2J6.A0d(100))), 20Y.A0K(20Y.A0d(20Y.A02(drawableA07, r3), false), this.A02 ? 2J6.A09() : ANS.A07())), f > 0.0f);
            long jA0d = 2J6.A0d(7);
            1Rt r23 = Fv5.A0U(2H1.A0w(r8, 1S9.A06(2J6.A09()), 1S9.A06(jA0d), 1S9.A06(2J6.A0H()), 1S9.A06(jA0d)), 56);
            2JR r29 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C1834LHb(zA0q ? ady.A2r : ady.A2o, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED, 1js.A0D, null, false));
            1Rt r42 = Fv6.A0V(r3, 2J6.A07());
            2JS r46 = 2JS.A07;
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new FDSText(1js.A2C, null, 5Hc.A0O, null, null, 2ZT.A0I(r53, zA0q ? 2132018816 : 2132018815)));
            1Rt r12 = ANS.A0P(r3, 2J6.A08());
            ArrayList arrayListA0z4 = 001.A0z();
            arrayListA0z4.add(new FDSText(1js.A1h, null, 5Hc.A0M, null, null, 2ZT.A0I(r53, 2132018817)));
            arrayListA0z3.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r46, r29, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, r29, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, r40, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
