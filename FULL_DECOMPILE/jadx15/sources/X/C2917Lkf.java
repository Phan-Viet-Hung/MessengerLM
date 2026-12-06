package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lkf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2917Lkf extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public emx A03;
    public String A04;

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        C5329MmZ c5329MmZ = C5329MmZ.A00;
        emx emxVar = this.A03;
        SpannableStringBuilder spannableStringBuilderA06 = c5329MmZ.A06(emxVar, this.A04, this.A00);
        20X r5 = 1Rt.A02;
        1Rt r10 = 2H1.A0V(r5, Fv5.A0t());
        2JS r15 = 2JS.A07;
        ArrayList arrayListA0z = 001.A0z();
        1PS r7 = r32.A0D;
        int i = this.A01;
        C4850Mch c4850Mch = emxVar.A0O;
        int iA00 = C4850Mch.A00(c4850Mch, 1js.A29);
        long jA0J = 2J6.A0J();
        arrayListA0z.add(C5329MmZ.A05(emxVar, r7, Integer.valueOf(iA00), i, jA0J, jA0J));
        1S9 r18 = Fv5.A0r();
        1Rt r17 = 2H1.A0T(r5, Fv5.A0m());
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0I = 2ZT.A0I(r32, this.A02);
        int iA01 = C4850Mch.A00(c4850Mch, 1js.A1h);
        long jA05 = 2J6.A05();
        Context context = r7.A0B;
        arrayListA0z2.add(8hY.A0F(AbstractC1602L6v.A0N(context, 4MF.A01(r7), MEL.HEADLINE4), r32, strA0I, iA01, jA05));
        arrayListA0z2.add(8hY.A0F(AbstractC1602L6v.A0M(context, 4MF.A01(r7), MEL.BODY4), r32, spannableStringBuilderA06, C4850Mch.A00(c4850Mch, 1js.A2C), jA05));
        arrayListA0z.add(new 2IP(r17, r18, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
