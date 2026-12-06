package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LsA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3382LsA extends 1NX {
    public static final Set A06 = AbstractC1605L6y.A07();
    public int A00;
    public MigColorScheme A01;
    public C2389LbC A02;
    public List A03;
    public Function1 A04;
    public Function1 A05;

    public 1Jx render(2Gk r37) {
        int iIntValue;
        int iIntValue2;
        1S9 r3;
        1Rt r16;
        20X r1 = Fv3.A0S(r37, 0);
        ArrayList arrayListA0z = 001.A0z();
        C2389LbC c2389LbC = this.A02;
        if (c2389LbC != null) {
            String str = c2389LbC.A01;
            if (str.length() == 0) {
                r3 = null;
                r16 = 2H1.A0m(r1, 4HX.A0R(16.0d), 4HX.A0R(4.0d));
            } else {
                r3 = null;
                r16 = 2H1.A0W(r1, 4HX.A0S(r37, 2132410381));
            }
            ArrayList arrayListA0z2 = 001.A0z();
            MigColorScheme migColorScheme = this.A01;
            int iChL = migColorScheme.ChL();
            Float fA0d = 7Bs.A0d();
            arrayListA0z2.add(8hY.A0S(r37, 2QL.A0Q(r1, r3, fA0d, r3, r3), str, iChL, 2, Fv6.A03()));
            arrayListA0z2.add(8hY.A0S(r37, 2QL.A0Q(r1, r3, fA0d, r3, r3), c2389LbC.A00, migColorScheme.BXA(), 1, Fv3.A04(str.length() > 0 ? 10 : 12)));
            arrayListA0z.add(new 2IP(r16, r3, r3, r3, r3, r3, r3, r3, arrayListA0z2, false));
            2m7 r4 = 2m6.A04(r37.A0D);
            r4.A25(this.A01.C41());
            r4.A26(0);
            r4.A24(0.5f);
            arrayListA0z.add(r4.A23());
        }
        for (WVw wVw : this.A03) {
            CharSequence charSequenceA0H = wVw.A06;
            CharSequence charSequenceA0I = charSequenceA0H;
            if (charSequenceA0H == null) {
                Integer num = wVw.A04;
                charSequenceA0I = num != null ? 2ZT.A0I(r37, num.intValue()) : "";
            }
            2JS r24 = 2JS.A04;
            1Rt r11 = 20Y.A0f(Fv7.A0Z(2QR.A06(2QR.A01(L8W.A00(2H1.A0m(r1, 4HX.A0S(r37, 2132410381), 1S9.A06(2ZT.A0C(r37, 2132410381))), wVw, 81), C6616NOn.A02(wVw, this, 110)), C6616NOn.A02(wVw, this, 111), 0.0f, 0.0f), charSequenceA0I), true);
            NPZ npz = new NPZ(wVw, 3);
            1Rt r19 = 1Th.A00(r1, r11, new HNA(npz), new Object[]{npz}, L75.A04(122));
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r26 = 2QL.A0Q(r1, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
            ArrayList arrayListA0z4 = 001.A0z();
            1PS r6 = r37.A0D;
            String str2 = wVw.A05;
            if (str2 != null) {
                iIntValue = this.A01.BXA();
            } else {
                Integer numValueOf = wVw.A01;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    Integer num2 = wVw.A02;
                    if (num2 != null) {
                        numValueOf = Integer.valueOf(MaterialYouTheme.getColor(r6.A0B, num2.intValue()));
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = this.A01.ChL();
                    }
                }
            }
            if (charSequenceA0H == null) {
                Integer num3 = wVw.A04;
                charSequenceA0H = num3 != null ? 2ZT.A0H(r37, num3.intValue()) : "";
            }
            int i = this.A00;
            long jA0b = 2J6.A0b(16.0f);
            20X r7 = 1Rt.A02;
            arrayListA0z4.add(8hY.A0S(r37, 2QL.A0Q(2H1.A0Q(r7, Fv6.A0y(r37)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), charSequenceA0H, iIntValue, i, jA0b));
            if (str2 != null) {
                arrayListA0z4.add(8hY.A0S(r37, 2QL.A0Q(2H1.A0Q(r7, Fv6.A0y(r37)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), str2, this.A01.BXA(), 3, 2J6.A0b(10.0f)));
            }
            arrayListA0z3.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            Context context = r6.A0B;
            Integer num4 = wVw.A03;
            if (num4 != null) {
                Drawable drawable = context.getDrawable(num4.intValue());
                if (str2 != null) {
                    iIntValue2 = this.A01.BX5();
                } else {
                    Integer numValueOf2 = wVw.A01;
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        Integer num5 = wVw.A02;
                        if (num5 != null) {
                            numValueOf2 = Integer.valueOf(MaterialYouTheme.getColor(context, num5.intValue()));
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = this.A01.ChL();
                        }
                    }
                }
                2KG r5 = AbstractC1601L6u.A0I(drawable, r6);
                r5.A23(iIntValue2);
                r5.A19(2132410457);
                r5.A10(2132410457);
                r5.A0R(1.0f);
                Fv7.A1H(r5, arrayListA0z3);
            }
            arrayListA0z.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        return Fv5.A0d(r1, arrayListA0z, false);
    }
}
