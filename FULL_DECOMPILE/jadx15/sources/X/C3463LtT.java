package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3463LtT extends 1NX {
    public final int A00;
    public final Drawable A01;
    public final C5304Mm0 A02;
    public final C4731Maj A03;
    public final M4P A04;
    public final String A05;
    public final Function1 A06;
    public final Function1 A07;
    public final boolean A08;
    public final 1Rt A09;
    public final 1Rt A0A;
    public final boolean A0B;

    public C3463LtT(Drawable drawable, 1Rt r2, 1Rt r3, C5304Mm0 c5304Mm0, C4731Maj c4731Maj, M4P m4p, String str, Function1 function1, Function1 function2, int i, boolean z, boolean z2) {
        csz.A0f(drawable);
        csz.A0g(r2);
        csz.A0j(function1);
        csz.A0m(c4731Maj);
        this.A04 = m4p;
        this.A08 = z;
        this.A01 = drawable;
        this.A09 = r2;
        this.A05 = str;
        this.A0A = r3;
        this.A06 = function1;
        this.A0B = z2;
        this.A00 = i;
        this.A03 = c4731Maj;
        this.A02 = c5304Mm0;
        this.A07 = function2;
    }

    public 1Jx render(2Gk r40) {
        boolean z;
        String str;
        csz.A0q(r40, 0);
        M4P m4p = this.A04;
        String str2 = m4p.A07;
        C6236N7p c6236N7p = null;
        Fqo fqoA04 = str2 != null ? 8f3.A04(str2, (java.util.Map) null) : null;
        C5304Mm0 c5304Mm0 = this.A02;
        if (c5304Mm0 == null || (str = m4p.A0A) == null || str.length() == 0) {
            z = false;
        } else {
            z = true;
            Integer num = m4p.A02;
            if (num != null) {
                int iIntValue = num.intValue();
                int i = this.A00;
                c6236N7p = new C6236N7p();
                c6236N7p.A01 = i;
                c6236N7p.A00 = iIntValue;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        r40.A09(-1475364786, 0);
        try {
            C6567NMp c6567NMpA08 = C6567NMp.A08(96);
            Object[] objArr = 1OA.A00;
            2Vu r13 = 2Vk.A01(r40, c6567NMpA08, objArr);
            r40.A07();
            r40.A09(-1475364785, 0);
            2Vu r14 = C6567NMp.A05(r40, objArr, 97);
            r40.A09(-1475364784, 0);
            2Vu r16 = C6567NMp.A05(r40, objArr, 95);
            r40.A09(-1475364783, 0);
            C4657MYf c4657MYf = (C4657MYf) 2Gp.A00(r40, new NMT(9, c6236N7p, r13, r14, this, r16, z), new Object[]{((MYH) m4p).A00, Integer.valueOf(this.A00), m4p.A02});
            r40.A07();
            r40.A09(-1475364782, 0);
            2Vw.A00(r40, new C1643L8k(11, c4657MYf, this, c6236N7p, z), new Object[]{Boolean.valueOf(z), c5304Mm0, c6236N7p, c4657MYf});
            r40.A07();
            20X r5 = this.A0A;
            if (r5 == null) {
                r5 = 1Rt.A02;
            }
            1Rt r25 = 2QR.A06(2QR.A07(r5, L89.A00(c4657MYf, this, c6236N7p, 75), 0.0f, 0.0f), new C6606NOd(17, c4657MYf, c6236N7p, this, r13, r14), 0.0f, 0.0f);
            2JS r30 = 2JS.A04;
            2JR r31 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            if (z && !4HX.A1X(r14) && 4HX.A1X(r13)) {
                arrayListA0z.add(new C3353Lrh(this.A09, null, C1618L7l.A04(this, 61), new C6554NMc(19, c4657MYf, r13, this, r40, r14), AbstractC5346Mmq.A07(r40, MGT.A0I)));
            } else {
                long jA07 = AbstractC5346Mmq.A07(r40, MGT.A0I);
                2IP r8 = AbstractC5199Mjb.A00(this.A01, r40, m4p, this.A08);
                int i2 = this.A0B ? 150 : 0;
                arrayListA0z.add(new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, r8, this.A09, fqoA04 != null ? C6206N6k.A00 : C6205N6j.A00, null, null, null, null, C1618L7l.A04(this, 62), null, null, L82.A01(100), i2, jA07, true, false, false));
            }
            return new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, r31, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
