package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lmo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3050Lmo extends 1NX {
    public Drawable A00;
    public MigColorScheme A01;
    public C2513LdO A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Code duplicated, block: B:36:0x0174 A[PHI: r1
      0x0174: PHI (r1v7 android.graphics.drawable.Drawable) = (r1v6 android.graphics.drawable.Drawable), (r1v20 android.graphics.drawable.Drawable) binds: [B:20:0x00d1, B:24:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r31) {
        csz.A0q(r31, 0);
        C2513LdO c2513LdO = this.A02;
        Integer num = c2513LdO.A02;
        String strA0I = num != null ? 2ZT.A0I(r31, num.intValue()) : "";
        1PS r3 = r31.A0D;
        Integer num2 = this.A02.A00;
        int color = num2 != null ? MaterialYouTheme.getColor(r3.A0B, num2.intValue()) : this.A01.ChL();
        Integer num3 = this.A02.A00;
        int color2 = num3 != null ? MaterialYouTheme.getColor(r3.A0B, num3.intValue()) : this.A01.ChL();
        r31.A09(187417219, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r31, C1664L9f.A03(r31, this, 91), new Object[]{this.A01, Boolean.valueOf(this.A04), Boolean.valueOf(this.A05)});
            2JS r18 = 2JS.A04;
            20X r6 = 1Rt.A02;
            1Rt r1 = 20Y.A02(drawableA07, 2H1.A0B(2H1.A0D(2H1.A0m(r6, Fv6.A0x(r31), 1S9.A06(2ZT.A04(r31))), 2ZT.A0C(r31, 2132410412)), 2ZT.A0C(r31, 2132410534)));
            if (this.A03) {
                r1 = 20Y.A0b(r1, true);
            }
            1Rt r10 = 20Y.A0f(Fv7.A0Z(C1612L7f.A00(r1, this, 14), strA0I), true);
            NPZ npz = new NPZ(this, 6);
            1Rt r13 = 1Th.A00(r6, r10, new HNF(npz), new Object[]{npz}, L7B.A06(163));
            ArrayList arrayListA0z = 001.A0z();
            Drawable drawable = this.A00;
            if (drawable != null) {
                2KG r8 = AbstractC1601L6u.A0I(drawable, r3);
                r8.A23(color2);
                r8.A19(2132410377);
                r8.A10(2132410377);
                r8.A0J();
                Fv7.A1H(r8, arrayListA0z);
            } else {
                Integer num4 = this.A02.A01;
                if (num4 != null) {
                    drawable = r3.A0B.getDrawable(num4.intValue());
                    if (drawable != null) {
                        2KG r9 = AbstractC1601L6u.A0I(drawable, r3);
                        r9.A23(color2);
                        r9.A19(2132410377);
                        r9.A10(2132410377);
                        r9.A0J();
                        Fv7.A1H(r9, arrayListA0z);
                    }
                }
            }
            Float fA0d = 7Bs.A0d();
            1Rt r20 = 2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            Integer num5 = this.A02.A02;
            arrayListA0z2.add(8hY.A0R(r31, 2QL.A0Q(2H1.A0P(r6, Fv6.A0x(r31)), (1S9) null, fA0d, (Float) null, (Float) null), num5 != null ? 2ZT.A0I(r31, num5.intValue()) : "", color, -1048592, 2J6.A04()));
            arrayListA0z.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (c2513LdO.A04 && this.A06) {
                2KG r4 = AbstractC1601L6u.A0I(4HX.A0I().A0C(1i4.A1u, 1zw.A05, color2), r3);
                r4.A23(color2);
                r4.A19(2132410377);
                r4.A10(2132410377);
                ANS.A18(r4, arrayListA0z);
            }
            return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
