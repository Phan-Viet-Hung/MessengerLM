package X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lq9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3257Lq9 extends 1NX {
    public static final long A02 = 2J6.A06();
    public AxX A00;
    public MigColorScheme A01;

    public 1Jx render(2Gk r63) {
        csz.A0q(r63, 0);
        AxX axX = this.A00;
        String str = axX.A00;
        20X r10 = 1Rt.A02;
        1Rt r52 = 2Jv.A01(AbstractC1601L6u.A0W(2QL.A07(2H1.A02(r10), 1.4117647f), r63, axX.A01 ? 2132607396 : 2132607395));
        ArrayList arrayListA0z = 001.A0z();
        2JS r46 = 2JS.A04;
        2JR r47 = 2JR.A03;
        1Rt r42 = 2H1.A03(2H1.A08(2QL.A0W(2QL.A06(r10), (Float) null, (Float) null, ANR.A0i(), (Float) null, (Float) null, Float.valueOf(56.833332f), (Float) null), 43.16667f), 26.117647f);
        ArrayList arrayListA0z2 = 001.A0z();
        SpannableString spannableStringA0I = AbstractC1600L6t.A0I(2ZT.A0I(r63, 2132024451));
        spannableStringA0I.setSpan(AbstractC1600L6t.A0J(1), 0, spannableStringA0I.length(), 33);
        20V r22 = 20V.A0B;
        2QF r20 = 2QF.A0I;
        MigColorScheme migColorScheme = this.A01;
        arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 20Y.A0D(20Y.A0K(AbstractC1601L6u.A0W(2H1.A0m(r10, Fv5.A0s(), Fv6.A0u(3)), r63, 2132542654), A02), 8.0f), (2Qs) null, 2QN.A04, r20, (5Dq) null, r22, migColorScheme, (4Yd) null, (4Yc) null, spannableStringA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, false, false, false, false, false));
        arrayListA0z.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r46, r47, (5tT) null, (String) null, arrayListA0z2, false));
        if (str != null) {
            arrayListA0z.add(new 2tA(2H1.A03(2H1.A08(2QL.A0W(2QL.A06(r10), (Float) null, (Float) null, Float.valueOf(57.058823f), (Float) null, (Float) null, Float.valueOf(6.666667f), (Float) null), 86.666664f), 42.941177f), new NPU(str, this, 3)));
        }
        return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
