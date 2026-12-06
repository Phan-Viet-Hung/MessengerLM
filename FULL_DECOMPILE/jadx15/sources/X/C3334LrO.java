package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LrO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3334LrO extends 1NX {
    public static final 1Rt A04 = 2H1.A0B(Fv3.A0T(), 2J6.A0d(500));
    public 1Rt A00;
    public java.util.Map A01;
    public NEV A02;
    public C5309Mm7 A03;

    public 1Jx render(2Gk r45) {
        String str;
        String str2;
        Long lValueOf;
        csz.A0q(r45, 0);
        float fA04 = AbstractC1602L6v.A04(r45, 2J6.A0E());
        r45.A09(1497105319, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r45, new NMA(fA04, 10), new Object[]{Float.valueOf(fA04)});
            NEV nev = this.A02;
            MQ1 mq1 = nev.A01;
            String str3 = mq1.A06;
            String strA00 = AbstractC5268Mku.A00(Long.valueOf(mq1.A02), str3, mq1.A07, new L7C(12));
            if (strA00 == null || !AbstractC5268Mku.A01(strA00)) {
                strA00 = null;
            }
            C5152Mhr c5152Mhr = nev.A00;
            InterfaceC7026Nbv interfaceC7026Nbv = null;
            if (c5152Mhr != null) {
                str = c5152Mhr.A05;
                str2 = c5152Mhr.A06;
                lValueOf = Long.valueOf(c5152Mhr.A02);
            } else {
                str = null;
                str2 = null;
                lValueOf = null;
            }
            String strA01 = AbstractC5268Mku.A00(lValueOf, str, str2, new L7C(12));
            if (strA01 == null || !AbstractC5268Mku.A01(strA01) || !AbstractC5268Mku.A01(strA01)) {
                strA01 = null;
            }
            r45.A09(1497105320, 0);
            Fqo fqo = (Fqo) 2Gp.A00(r45, new C6516NKq(strA01, this, 20), new Object[]{strA01, this.A01});
            r45.A07();
            r45.A09(1497105321, 0);
            2np r12 = C6564NMm.A00(r45, 166);
            r45.A09(1497105322, 0);
            Function1 function1 = (Function1) 2Gp.A00(r45, FwJ.A00(r12, 47), new Object[0]);
            r45.A07();
            if (strA00 == null) {
                return null;
            }
            boolean zEquals = strA00.equals(str3);
            String str4 = mq1.A04;
            if (str4 == null) {
                str4 = strA00;
            }
            String str5 = mq1.A05;
            if (str5 == null) {
                str5 = "video/mp4";
            }
            Iterator itA0i = Fv9.A0i(InterfaceC7026Nbv.class, this.A03);
            while (itA0i.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                5wd r3 = Fv3.A15(entryA1A);
                Object value = entryA1A.getValue();
                if (Fv4.A1b(InterfaceC7026Nbv.class, r3)) {
                    interfaceC7026Nbv = (InterfaceC7026Nbv) (value instanceof InterfaceC7026Nbv ? value : null);
                    break;
                }
            }
            float f = mq1.A01;
            float f2 = mq1.A00;
            float fA03 = 1Zw.A03((f <= 0.0f || f2 <= 0.0f) ? 1.0f : f / f2, 0.75f, 1.91f);
            C4713MaP c4713MaPA00 = AbstractC5256Mki.A00(r45);
            1Rt r24 = 2QL.A0E(AbstractC1600L6t.A0S(), Fv8.A0o());
            1Rt r4 = 2QR.A07(20Y.A0d(20Y.A02(gradientDrawableA09, 2QL.A07(A04, fA03)), true), C6615NOm.A04(c4713MaPA00, this, 135), 0.0f, 0.0f);
            if (interfaceC7026Nbv != null) {
                r4 = Fv4.A0V(Fv3.A0U(20Y.A0T(r4, new C6591NNo(r45, r12, c4713MaPA00, interfaceC7026Nbv, this, strA00, str4, str5, strA01, zEquals))), r45, 2132029594);
            }
            1Rt r5 = this.A00.A00(r4);
            2JS r8 = 2JS.A04;
            2JR r9 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            if (strA01 != null) {
                arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, fqo, (5Tr) null, r24, "MetaAIRichResponseVideoComponent", 0, false, true, false, false));
            }
            arrayListA0z.add(new TjU((Drawable) null, r24, (Integer) null, 0Rv.A0C, strA00, str4, function1, 0L, true, true, false));
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
