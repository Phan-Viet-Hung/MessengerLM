package X;

import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.LpU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3216LpU extends 1NX {
    public Fuk A00;

    public static final 2IP A03(Drawable drawable, 65P r53, 1Rt r54, MO1 mo1, String str) {
        boolean z;
        int i;
        int iA06 = AbstractC5346Mmq.A06(r53, MGY.A29, null);
        1Rt r47 = 20Y.A0G(r54, iA06);
        ArrayList arrayListA0z = 001.A0z();
        Integer num = mo1.A01;
        boolean zA1W = 001.A1W(num, 0Rv.A00);
        boolean z2 = num == 0Rv.A0C;
        8f2 r7 = AbstractC1601L6u.A0J(r53);
        Fv4.A0y(mo1.A00, r7, (java.util.Map) null);
        r7.A26(MW0.A00);
        r7.A28("VoiceCardAttachmentGridComponent");
        20X r0 = 1Rt.A02;
        1Rt r3 = 2QL.A06(r0);
        long jA07 = ANS.A07();
        2Ii.A00(r7, 2QL.A0E(r3, 1S9.A06(jA07)));
        ANS.A1B(r7, arrayListA0z);
        if (z2) {
            1Rt r17 = 20Y.A0G(2QL.A0E(2QL.A06(r0), 1S9.A06(jA07)), iA06);
            2JS r21 = 2JS.A04;
            2JR r22 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            z = true;
            i = 24;
            AbstractC1601L6u.A1R(Fv7.A0V(r0), 7HS.A1A, AbstractC1600L6t.A0u(), arrayListA0z2);
            arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, arrayListA0z2, false));
        } else {
            z = false;
            i = 24;
        }
        if (str != null) {
            1Rt r4 = 2QL.A0E(2QL.A06(r0), 1S9.A06(jA07));
            if (z) {
                iA06 = 0;
            }
            1Rt r37 = 20Y.A0G(r4, iA06);
            2JS r41 = 2JS.A04;
            2JR r42 = z ? 2JR.A05 : 2JR.A03;
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new C3489Ltt(null, null, z ? 2H1.A0L(r0, Fv6.A0u(22)) : Fv6.A0P(r0, jA07), 1QN.A07, null, 1RT.A03, MGY.A06, MGV.A0B, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z3, false));
        }
        if (zA1W) {
            1Rt r23 = 2QL.A0E(2QL.A06(r0), 1S9.A06(jA07));
            2JS r18 = 2JS.A04;
            2JR r19 = 2JR.A03;
            ArrayList arrayListA0z4 = 001.A0z();
            1Rt r13 = 20Y.A02(drawable, Fv8.A0S(r0, 52));
            ArrayList arrayListA0z5 = 001.A0z();
            Fv5.A1B((Drawable) null, Fv8.A0S(r0, i), arrayListA0z5, AbstractC5346Mmq.A06(r53, MGY.A06, null), 0);
            arrayListA0z4.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z4, false));
        }
        return new 2IP(r47, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r40) throws 0S4 {
        int i;
        String strA11;
        csz.A0q(r40, 0);
        r40.A09(572954907, 0);
        try {
            Fuk fuk = this.A00;
            if (fuk == null) {
                fuk = MW0.A01;
            }
            List list = (List) 4a9.A01(r40, fuk);
            r40.A07();
            r40.A09(572954908, 0);
            List listA13 = Fv7.A13(r40, FwJ.A00(list, 56), new Object[]{list});
            DisplayMetrics displayMetricsA0D = 7Bs.A0D(r40.A0D.A0B);
            float f = (displayMetricsA0D.widthPixels / displayMetricsA0D.density) - 48.0f;
            if (f > 345.0f) {
                f = 345.0f;
            }
            r40.A09(572954909, 0);
            Unit unit = Unit.INSTANCE;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r40, FwJ.A00(r40, 54), new Object[]{unit});
            r40.A09(572954910, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r40, FwJ.A00(r40, 55), new Object[]{unit});
            if (listA13.isEmpty()) {
                return null;
            }
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((MO1) it.next()).A01 == 0Rv.A0C && (i = i + 1) < 0) {
                        3Bc.A0K();
                        throw 0S4.createAndThrow();
                    }
                }
            }
            int size = list.size() - listA13.size();
            if (i > 0) {
                strA11 = Fv8.A11(r40, i, 2131886342);
            } else {
                strA11 = size > 0 ? Fv8.A11(r40, size, 2131886343) : null;
            }
            int iA0C = 18k.A0C(listA13);
            20X r2 = 1Rt.A02;
            1Rt r29 = 20Y.A0d(20Y.A02(drawableA00, Fv6.A0c(2QL.A04(Fv7.A0X(r2, f)), Fv6.A0p(), 2J6.A0Z())), true);
            ArrayList arrayListA0z = 001.A0z();
            int size2 = listA13.size();
            if (size2 != 1) {
                Float fValueOf = Float.valueOf(1.0f);
                1Rt r18 = 2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                if (size2 != 2) {
                    MO1 mo1 = (MO1) listA13.get(0);
                    String str = null;
                    if (iA0C == 0) {
                        str = strA11;
                    }
                    arrayListA0z2.add(A03(drawableA01, r40, 2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null), mo1, str));
                    MO1 mo2 = (MO1) listA13.get(1);
                    String str2 = null;
                    if (1 == iA0C) {
                        str2 = strA11;
                    }
                    1Rt r11 = 2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null);
                    long jA0d = 2J6.A0d(2);
                    arrayListA0z2.add(A03(drawableA01, r40, Fv6.A0V(r11, jA0d), mo2, str2));
                    arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    1Rt r17 = ANS.A0P(2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null), jA0d);
                    ArrayList arrayListA0z3 = 001.A0z();
                    MO1 mo3 = (MO1) listA13.get(2);
                    String str3 = null;
                    if (2 == iA0C) {
                        str3 = strA11;
                    }
                    arrayListA0z3.add(A03(drawableA01, r40, 2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null), mo3, str3));
                    if (listA13.size() > 3) {
                        MO1 mo4 = (MO1) listA13.get(3);
                        String str4 = null;
                        if (3 == iA0C) {
                            str4 = strA11;
                        }
                        arrayListA0z3.add(A03(drawableA01, r40, Fv6.A0V(2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null), jA0d), mo4, str4));
                    }
                    arrayListA0z.add(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                } else {
                    MO1 mo5 = (MO1) listA13.get(0);
                    String str5 = null;
                    if (iA0C == 0) {
                        str5 = strA11;
                    }
                    arrayListA0z2.add(A03(drawableA01, r40, 2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null), mo5, str5));
                    MO1 mo6 = (MO1) listA13.get(1);
                    String str6 = null;
                    if (1 == iA0C) {
                        str6 = strA11;
                    }
                    arrayListA0z2.add(A03(drawableA01, r40, 2H1.A0I(2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null), Fv6.A0u(2)), mo6, str6));
                    arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                }
            } else {
                MO1 mo7 = (MO1) listA13.get(0);
                String str7 = null;
                if (iA0C == 0) {
                    str7 = strA11;
                }
                arrayListA0z.add(A03(drawableA01, r40, 2QL.A0Q(r2, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), mo7, str7));
            }
            return new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
