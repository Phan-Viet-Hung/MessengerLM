package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.LpR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3213LpR extends 1NX {
    public List A00;

    public static final 2JV A03(65P r16, 1Rt r17, String str) {
        GradientDrawable gradientDrawableA0A = Fv7.A0A();
        AbstractC5346Mmq.A0O(gradientDrawableA0A, r16, MGY.A3K);
        20X r2 = 1Rt.A02;
        1Rt r3 = 20Y.A02(gradientDrawableA0A, 2QL.A06(Fv8.A0P(r2, 22.0f))).A00(r17);
        2JS r8 = 2JS.A04;
        2JR r9 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new C3354Lri(8f3.A04(str, (java.util.Map) null), Fv4.A0S(r2, 2J6.A0Y()), null, null, null));
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r21) {
        20X r9 = Fv3.A0S(r21, 0);
        1Rt r10 = Fv4.A0S(r9, 2J6.A0P());
        ArrayList arrayListA0z = 001.A0z();
        List list = this.A00;
        String str = (String) QJb.A0y(list);
        long jA07 = ANS.A07();
        arrayListA0z.add(A03(r21, 2QL.A0I(r9, 1S9.A06(jA07), 1S9.A06(jA07)), str));
        arrayListA0z.add(A03(r21, AbstractC1603L6w.A0L(r9, jA07), (String) QJb.A13(list, 1)));
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
