package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Luc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3533Luc extends 1NX {
    public Drawable A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public WVw A03;
    public Integer A04;
    public Integer A05;
    public boolean A06;

    private final 2KB A03(1PS r6) {
        int iIntValue;
        WVw wVw = this.A03;
        if (wVw.A05 != null) {
            iIntValue = this.A02.BX5();
        } else {
            Integer numValueOf = wVw.A01;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer num = wVw.A02;
                if (num != null) {
                    numValueOf = Integer.valueOf(MaterialYouTheme.getColor(r6.A0B, num.intValue()));
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = this.A02.ChL();
                }
            }
        }
        2KG r2 = 2KB.A04(r6);
        Drawable drawable = this.A00;
        if (drawable == null) {
            Context context = r6.A0B;
            Integer num2 = wVw.A03;
            if (num2 == null) {
                return null;
            }
            drawable = context.getDrawable(num2.intValue());
        }
        r2.A26(drawable);
        r2.A23(iIntValue);
        r2.A19(2132410457);
        r2.A10(2132410457);
        r2.A0J();
        r2.A0B();
        return r2.A00;
    }

    private final 1Rq A04(65P r12, CharSequence charSequence, int i, int i2, int i3) {
        long jA0b = 2J6.A0b(i2);
        boolean z = this.A06;
        20X r1 = 1Rt.A02;
        1S9 r0 = Fv6.A0y(r12);
        return 8hY.A0S(r12, 2QL.A0Q(z ? 2H1.A0Q(r1, r0) : 2H1.A0P(r1, r0), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), charSequence, i, i3, jA0b);
    }

    public 1Jx render(2Gk r29) {
        int iIntValue;
        2KB r0;
        csz.A0q(r29, 0);
        WVw wVw = this.A03;
        String strA0I = wVw.A06;
        if (strA0I == null) {
            Integer num = wVw.A04;
            strA0I = num != null ? 2ZT.A0I(r29, num.intValue()) : "";
        }
        2JS r16 = 2JS.A04;
        1Rt r4 = 1Rt.A02;
        1Rt r1 = 2H1.A0m(r4, 4HX.A0S(r29, 2132410381), 1S9.A06(2ZT.A0C(r29, 2132410381)));
        Integer num2 = this.A05;
        1Rt r8 = 20Y.A0f(Fv7.A0Z(C1612L7f.A00(Fv5.A0b(r1, r29, num2 != null ? num2.intValue() : 2132410412), this, 13), strA0I), true);
        NPZ npz = new NPZ(this, 5);
        1Rt r11 = 1Th.A00(r4, r8, new HNE(npz), new Object[]{npz}, L7B.A06(160));
        ArrayList arrayListA0z = 001.A0z();
        boolean z = this.A06;
        if (z) {
            r4 = 2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        } else {
            2KB r2 = A03(r29.A0D);
            if (r2 != null) {
                arrayListA0z.add(r2);
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        1PS r3 = r29.A0D;
        WVw wVw2 = this.A03;
        if (wVw2.A05 != null) {
            iIntValue = this.A02.BXA();
        } else {
            Integer numValueOf = wVw2.A01;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer num3 = wVw2.A02;
                if (num3 != null) {
                    numValueOf = Integer.valueOf(MaterialYouTheme.getColor(r3.A0B, num3.intValue()));
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = this.A02.ChL();
                }
            }
        }
        CharSequence charSequenceA0H = wVw2.A06;
        if (charSequenceA0H == null) {
            Integer num4 = wVw2.A04;
            charSequenceA0H = num4 != null ? 2ZT.A0H(r29, num4.intValue()) : "";
        }
        Integer num5 = this.A04;
        arrayListA0z2.add(A04(r29, charSequenceA0H, iIntValue, 16, num5 != null ? num5.intValue() : 1));
        int iBXA = this.A02.BXA();
        String str = this.A03.A05;
        if (str != null) {
            arrayListA0z2.add(A04(r29, str, iBXA, 10, 3));
        }
        arrayListA0z.add(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (z && (r0 = A03(r3)) != null) {
            arrayListA0z.add(r0);
        }
        return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
