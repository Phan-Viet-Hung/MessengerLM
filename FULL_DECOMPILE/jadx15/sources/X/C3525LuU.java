package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LuU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3525LuU extends 1NX {
    public final float A00;
    public final long A01;
    public final Integer A02;
    public final Integer A03;
    public final Function0 A04;
    public final Function1 A05;

    public C3525LuU(Integer num, Integer num2, Function0 function0, Function1 function1, float f, long j) {
        this.A03 = num;
        this.A05 = function1;
        this.A01 = j;
        this.A00 = f;
        this.A04 = function0;
        this.A02 = num2;
    }

    public static final TlD A03(65P r8, C3525LuU c3525LuU) {
        int iA06 = AbstractC5346Mmq.A06(r8, MGY.A06, null);
        long jA0Y = 2J6.A0Y();
        1PW r2 = r8.Ctt();
        return new TlD(AbstractC5346Mmq.A0H(r8, Fv4.A0S(1Rt.A02, 2J6.A0Q()), MGY.A3c, null), new NNG(r8, c3525LuU, AbstractC1601L6u.A00(r2, jA0Y), AbstractC1601L6u.A00(r2, 2J6.A0c(2.5f)), iA06));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r70) throws 0Up {
        int i;
        String str;
        int iIntValue;
        Object[] objArrCopyOf;
        String str2;
        String strA0M;
        Locale locale;
        Object[] objArrA1b;
        String str3;
        20X r10 = Fv3.A0S(r70, 0);
        1Rt r2 = C6612NOj.A00(Fv7.A0W(2QL.A0E(2QL.A06(r10), Fv8.A0o())), this, 122);
        Integer num = this.A03;
        int iIntValue2 = num.intValue();
        if (iIntValue2 == 0) {
            i = 2132029891;
        } else if (iIntValue2 == 1) {
            i = 2132029888;
        } else if (iIntValue2 == 3) {
            i = 2132029892;
        } else {
            if (iIntValue2 != 2) {
                throw 18k.A1A();
            }
            i = 2132029889;
        }
        1Rt r57 = 2Jv.A09(Fv4.A0V(r2, r70, i), num != 0Rv.A0C ? "android.widget.Button" : "android.view.View");
        1Rz r12 = Fv3.A0a();
        C6615NOm c6615NOmA04 = C6615NOm.A04(r70, this, num != 0Rv.A0N ? 120 : 121);
        2JR r52 = 2JR.A03;
        2JS r51 = 2JS.A04;
        1Rt r47 = Fv7.A0W(2QL.A0Q(2QL.A0C(AbstractC1600L6t.A0S(), Fv8.A0o()), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null));
        1Rz r1 = Fv3.A0a();
        c6615NOmA04.invoke(r1);
        r12.A00(new 2IP(r47, (1S9) null, (1S9) null, (2JS) null, r51, r52, (5tT) null, (String) null, r1.A00, false));
        if (iIntValue2 == 0) {
            1Rt r23 = 2QL.A06(r10);
            1S9 r29 = Fv6.A0o();
            long jA0T = 2J6.A0T();
            1Rt r46 = 2QL.A0P(r23, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r29, 1S9.A06(jA0T), (1S9) null);
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            MGY mgy = MGY.A06;
            int iA06 = AbstractC5346Mmq.A06(r70, mgy, null);
            long jA0c = 2J6.A0c(1.0f);
            1PW r4 = r70.A0D.A0E;
            float fA00 = AbstractC1601L6u.A00(r4, jA0c);
            long jA0a = 2J6.A0a();
            AbstractC1604L6x.A0u(Fv5.A0R(Fv4.A0P(r10, 15.0f), 18.0f), arrayListA0z2, new fd9(this, fA00, AbstractC1601L6u.A00(r4, jA0a), AbstractC1601L6u.A00(r4, 2J6.A0c(2.5f)), AbstractC1601L6u.A00(r4, jA0a), iA06, 1));
            Integer num2 = this.A02;
            if (num2 == null || (iIntValue = num2.intValue()) < 0) {
                str = "0:00";
            } else {
                int i2 = iIntValue / 3600;
                int i3 = (iIntValue % 3600) / 60;
                int i4 = iIntValue % 60;
                Locale locale2 = Locale.US;
                if (i2 > 0) {
                    objArrCopyOf = Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 3);
                    str2 = "%d:%02d:%02d";
                } else {
                    objArrCopyOf = Arrays.copyOf(18n.A1Z(i3, i4), 2);
                    str2 = "%d:%02d";
                }
                str = String.format(locale2, str2, objArrCopyOf);
            }
            arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0P(r10, 1S9.A06(jA0T)), 1QN.A07, null, 1RT.A03, mgy, MGV.A08, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            r12.A00(new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        } else if (iIntValue2 == 1) {
            long j = this.A01;
            if (j > 0) {
                GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                AbstractC5346Mmq.A0O(gradientDrawableA08, r70, MGY.A1g);
                long jA0Z = 2J6.A0Z();
                1PW r7 = r70.A0D.A0E;
                gradientDrawableA08.setCornerRadius(AbstractC1601L6u.A00(r7, jA0Z));
                1Rt r24 = 2QL.A06(r10);
                long jA0T2 = 2J6.A0T();
                1Rt r59 = 2QL.A0P(r24, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0T2), 1S9.A06(jA0T2), (1S9) null);
                ArrayList arrayListA0z3 = 001.A0z();
                1Rt r48 = Fv6.A0e(20Y.A02(gradientDrawableA08, AbstractC5346Mmq.A0H(r70, r10, MGY.A3c, null)), Fv6.A0r(), 2J6.A0S());
                ArrayList arrayListA0z4 = 001.A0z();
                MGY mgy2 = MGY.A06;
                int iA07 = AbstractC5346Mmq.A06(r70, mgy2, null);
                long jA0X = 2J6.A0X();
                AbstractC1604L6x.A0u(Fv4.A0S(r10, jA0X), arrayListA0z4, new fd1(this, AbstractC1601L6u.A00(r7, 2J6.A0c(1.5f)), AbstractC1601L6u.A00(r7, jA0X), iA07, 2));
                double d = j / 1024.0d;
                double d2 = d / 1024.0d;
                double d3 = d2 / 1024.0d;
                if (d3 >= 1.0d) {
                    locale = Locale.US;
                    objArrA1b = Dhh.A1b(Double.valueOf(d3), 1);
                    str3 = "%.1f GB";
                } else if (d2 >= 1.0d) {
                    locale = Locale.US;
                    objArrA1b = Dhh.A1b(Double.valueOf(d2), 1);
                    str3 = "%.1f MB";
                } else {
                    if (d >= 1.0d) {
                        locale = Locale.US;
                        objArrA1b = Dhh.A1b(Double.valueOf(d), 1);
                        str3 = "%.0f KB";
                    } else {
                        strA0M = 0SF.A0M(j, " B");
                    }
                    arrayListA0z4.add(new C3489Ltt(null, null, 2H1.A0P(r10, 1S9.A06(jA0T2)), 1QN.A07, null, 1RT.A03, mgy2, MGV.A0y, GqK.A00, strA0M, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    arrayListA0z3.add(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    r12.A00(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                }
                strA0M = String.format(locale, str3, objArrA1b);
                arrayListA0z4.add(new C3489Ltt(null, null, 2H1.A0P(r10, 1S9.A06(jA0T2)), 1QN.A07, null, 1RT.A03, mgy2, MGV.A0y, GqK.A00, strA0M, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z3.add(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                r12.A00(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
        } else if (iIntValue2 == 2) {
            float fA04 = AbstractC1602L6v.A04(r70, 2J6.A0a());
            1Rt r13 = 2QL.A06(r10);
            long jA0T3 = 2J6.A0T();
            1Rt r25 = 2QL.A0P(r13, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0T3), 1S9.A06(jA0T3), (1S9) null);
            ArrayList arrayListA0z5 = 001.A0z();
            AbstractC1604L6x.A0u(Fv7.A0a(C6612NOj.A00(Fv8.A0P(r10, 28.0f), this, 123), 2ZT.A0I(r70, 2132029887)), arrayListA0z5, new NOM(r70, this, fA04, 5));
            r12.A00(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        }
        return new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r12.A00, false);
    }
}
