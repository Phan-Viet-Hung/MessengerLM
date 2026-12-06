package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LiD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2765LiD extends 1NX {
    public MigColorScheme A00;
    public Function1 A01;
    public boolean A02;

    public 1Jx render(2Gk r92) {
        csz.A0q(r92, 0);
        r92.A09(1017601276, 0);
        try {
            L75 l75A04 = L75.A04(75);
            Object[] objArr = 1OA.A00;
            2Vu r8 = ANR.A0U(r92, l75A04, objArr);
            r92.A09(1017601277, 0);
            1Pz r4 = (1Pz) ANR.A0U(r92, L75.A04(76), objArr).getValue();
            r92.A09(1017601278, 0);
            2np r11 = L75.A00(r92, 73);
            boolean zA1b = Fv7.A1b(r8);
            boolean z = !zA1b;
            r92.A09(1017601279, 0);
            List listA13 = Fv7.A13(r92, L75.A04(74), new Object[0]);
            r92.A09(1017601280, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r92, C1617L7k.A04(this, 6), new Object[0]);
            2JS r74 = 2JS.A04;
            20X r6 = 1Rt.A02;
            1Rt r12 = 2H1.A02(r6);
            long jA0E = 2J6.A0E();
            1Rt r1 = 2H1.A0s(r12, 1S9.A06(jA0E), Fv5.A0t(), Fv5.A0o());
            MigColorScheme migColorScheme = this.A00;
            1Rt r80 = Fv5.A0X(r1, migColorScheme);
            ArrayList arrayListA0z = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r69 = 2H1.A0m(20Y.A02(gradientDrawableA09, 2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null)), 1S9.A06(jA0E), Fv6.A0u(4));
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r92, 2132020496);
            int iChL = migColorScheme.ChL();
            int iCyd = migColorScheme.Cyd();
            long jA04 = 2J6.A04();
            1Rt r46 = 2QR.A07(2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null), L8U.A00(r11, r4, this, r92, 24), 0.0f, 0.0f);
            L8W l8wA03 = L8W.A03(r8, 32);
            Typeface typeface = Typeface.DEFAULT;
            csz.A0b(typeface);
            arrayListA0z2.add(CvR.A00(typeface, (Drawable) null, (InputFilter) null, (TextUtils.TruncateAt) null, (TextWatcher) null, r4, r92, r46, "", strA0I, listA13, l8wA03, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, iChL, iCyd, 8388627, 1, 4, 1, 0, 0, jA04, true, true, false));
            arrayListA0z.add(new 2JV(r69, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r74, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            2JR r50 = 2JR.A03;
            1Rt r45 = 20Y.A0T(20Y.A0b(Fv4.A0S(r6, 2J6.A0D()), z), L8U.A00(r8, r4, this, r92, 25));
            ArrayList arrayListA0z3 = 001.A0z();
            String strA0I2 = 2ZT.A0I(r92, 2132020509);
            arrayListA0z3.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, !zA1b ? 2QF.A0B : 2QF.A0A, (5Dq) null, 20V.A02, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, r74, r50, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2JV(r80, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r74, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r92.A07();
            throw th;
        }
    }
}
