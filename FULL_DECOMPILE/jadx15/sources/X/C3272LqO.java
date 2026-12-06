package X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.messaging.gadget.data.model.PetAction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LqO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3272LqO extends 1NX {
    public C2450LcH A00;
    public MigColorScheme A01;
    public Function1 A02;

    private final 2JV A03(1i4 r41, String str, String str2, Function0 function0, boolean z) {
        20X r1 = 1Rt.A02;
        Float fValueOf = Float.valueOf(1.0f);
        1Rt r4 = 20Y.A0C(r1, z ? 1.0f : 0.4f);
        2QH r6 = 2QH.A04;
        1Rt r3 = 2Jv.A01(Fv7.A0Z(2H1.A0m(r4, 1S9.A07(r6), Fv5.A0l()), str2));
        if (z) {
            r3 = C6614NOl.A00(r3, function0, 104);
        }
        2JS r34 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        MigColorScheme migColorScheme = this.A01;
        arrayListA0z.add(new 8zP(ImageView.ScaleType.CENTER_INSIDE, r41, 1zw.A07, 2QL.A0Q(Fv7.A0V(r1), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A0J, migColorScheme, r41 == 1i4.A2t ? 0Rv.A01 : 0Rv.A00));
        20V r14 = 20V.A09;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0I(2QL.A0Q(r1, (1S9) null, fValueOf, fValueOf, (Float) null), 1S9.A07(r6)), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, r14, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r34, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r23) {
        csz.A0q(r23, 0);
        MigColorScheme migColorScheme = this.A01;
        20X r6 = 1Rt.A02;
        1Rt r1 = 2H1.A0D(r6, 2J6.A0d(200));
        2QH r11 = 2QH.A07;
        1Rt r12 = 2H1.A0V(r6, 1S9.A07(r11));
        ArrayList arrayListA0z = 001.A0z();
        C2450LcH c2450LcH = this.A00;
        PetAction petAction = c2450LcH.A00;
        1i4 r15 = RqO.A03(petAction);
        String strA0I = 2ZT.A0I(r23, RqO.A02(petAction));
        C2450LcH c2450LcH2 = this.A00;
        String strA0J = 2ZT.A0J(r23, c2450LcH2.A02, RqO.A01(c2450LcH2.A00));
        Integer num = c2450LcH2.A01;
        if (num != null) {
            strA0J = Fv5.A0y(r23, strA0J, 2ZT.A0I(r23, num.intValue()), 2132024106);
        }
        String str = strA0J;
        arrayListA0z.add(A03(r15, strA0I, str, C1629L7w.A03(this, 110), c2450LcH.A03));
        Fv4.A1J(2H1.A0F(r6, 1S9.A07(r11)), migColorScheme, arrayListA0z, 0);
        arrayListA0z.add(A03(1i4.A58, 2ZT.A0I(r23, 2132024155), 2ZT.A0I(r23, 2132024155), C1629L7w.A03(this, 111), true));
        return new GVb(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r1, migColorScheme, false);
    }
}
