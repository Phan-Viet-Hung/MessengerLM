package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LgC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2640LgC extends 1NX {
    public MetaAiPsiMessageModel A00;

    public 1Jx render(2Gk r77) {
        20X r0 = Fv3.A0S(r77, 0);
        long jA0V = 2J6.A0V();
        1Rt r2 = 2H1.A02(2H1.A0S(r0, 1S9.A06(jA0V)));
        long jA0X = 2J6.A0X();
        1Rt r66 = Fv6.A0O(r2, jA0X);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r56 = 2QL.A0Q(r0, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        MetaAiPsiMessageModel metaAiPsiMessageModel = this.A00;
        String str = metaAiPsiMessageModel.A01;
        MGV mgv = MGV.A0D;
        MGY mgy = MGY.A2p;
        long jA0c = 2J6.A0c(42.0f);
        1Rt r20 = Fv6.A0V(r0, jA0c);
        1QN r21 = 1QN.A07;
        1RT r23 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z2.add(new C3489Ltt(null, null, r20, r21, null, r23, mgy, mgv, gqK, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        2JS r50 = 2JS.A04;
        ArrayList arrayListA0z3 = 001.A0z();
        arrayListA0z3.add(new C3354Lri(8f3.A04(metaAiPsiMessageModel.A02, (java.util.Map) null), 2QL.A0Q(Fv8.A0P(r0, 28.0f), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), null, null, null));
        GradientDrawable gradientDrawableA08 = Fv4.A08(0);
        AbstractC5346Mmq.A0O(gradientDrawableA08, r77, MGY.A2A);
        Context context = r77.A0D.A0B;
        csz.A0o(context);
        gradientDrawableA08.setCornerRadius(18.0f * 18m.A00(context));
        String str2 = metaAiPsiMessageModel.A00;
        MGV mgv2 = MGV.A02;
        arrayListA0z3.add(new C3489Ltt(null, null, 2H1.A05(Fv6.A0V(2QL.A03(2H1.A0W(20Y.A02(gradientDrawableA08, r0), Fv5.A0t())), jA0X), 85.0f), r21, null, r23, MGY.A2d, mgv2, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2JV(r0, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r50, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z2.add(new C3489Ltt(null, null, Fv6.A0V(r0, jA0c), r21, null, r23, mgy, mgv, gqK, metaAiPsiMessageModel.A03, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2IP(AbstractC5346Mmq.A0H(r77, 2H1.A02(Fv6.A0f(Fv5.A0U(r0, 1), 1S9.A06(jA0c), jA0V)), MGY.A3D, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        arrayListA0z.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
