package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ljp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2865Ljp extends 1NX {
    public String A00;
    public Function0 A01;
    public Function1 A02;
    public boolean A03;

    public 1Jx render(2Gk r67) {
        1PS r2 = Fv3.A0N(r67);
        int iA01 = Fv5.A01(1js.A1h, r2);
        int iA02 = Fv5.A01(1js.A1M, r2);
        int iA03 = Fv5.A01(1js.A1y, r2);
        1js r21 = 1js.A29;
        APF apf = new APF(iA03, 0, 15, false, r2.A0E.A03(18.0f), 0);
        long jA0G = AbstractC1602L6v.A0G(4MF.A01(r2), 69D.A0f);
        r67.A09(-799698919, 0);
        try {
            1Pz r6 = (1Pz) L7B.A04(r67, new Object[0], 79);
            r67.A07();
            2JS r10 = 2JS.A04;
            20X r3 = 1Rt.A02;
            1Rt r55 = 2H1.A0U(Fv5.A0U(r3, 56), 1S9.A06(jA0G));
            ArrayList arrayListA0z = 001.A0z();
            ady adyVar = ady.A2o;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.OUTLINE;
            EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_20;
            L79 l79 = L78.A00;
            long jA09 = 2J6.A09();
            arrayListA0z.add(new C1834LHb(adyVar, enumC4248MHx, enumC4250MHz, r21, (L78) ((L78) AbstractC1610L7d.A09(l79, 1S9.A06(jA09)).A0L(r10)).A0R(C6611NOi.A03(this, 93)).A0G(2ZT.A0I(r67, 2132038418)), false));
            1Rt r0 = 2H1.A0C(r3, 2J6.A0A());
            Float fA0d = 7Bs.A0d();
            1Rt r44 = 20Y.A02(apf, Fv6.A0O(2QL.A0Q(r0, (1S9) null, fA0d, (Float) null, (Float) null), jA09));
            ArrayList arrayListA0z2 = 001.A0z();
            ady adyVar2 = ady.ADL;
            EnumC4250MHz enumC4250MHz2 = EnumC4250MHz.FILLED;
            EnumC4248MHx enumC4248MHx2 = EnumC4248MHx.SIZE_32;
            long jA0H = 2J6.A0H();
            arrayListA0z2.add(new C1834LHb(adyVar2, enumC4248MHx2, enumC4250MHz2, r21, (L78) AbstractC1610L7d.A09(l79.A0Q(jA0H).A0P(jA0H), 1S9.A06(jA09)).A0L(r10), false));
            String str = this.A00;
            long jA04 = 2J6.A04();
            1Rt r1 = 20Y.A0B(20Y.A0S(2H1.A0F(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), Fv6.A0u(-5)), "StatusLocationSearchInput"));
            if (this.A03) {
                r1 = 2QR.A04(r1, C6616NOn.A02(r6, r67, 160));
            }
            C6611NOi c6611NOiA03 = C6611NOi.A03(this, 94);
            Typeface typeface = Typeface.DEFAULT;
            csz.A0b(typeface);
            arrayListA0z2.add(CvR.A00(typeface, (Drawable) null, (InputFilter) null, (TextUtils.TruncateAt) null, (TextWatcher) null, r6, r67, r1, "", str, (List) null, c6611NOiA03, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, iA01, iA02, 8388627, 1, Integer.MAX_VALUE, 1, 0, 3, jA04, true, false, false));
            arrayListA0z.add(new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r67.A07();
            throw th;
        }
    }
}
