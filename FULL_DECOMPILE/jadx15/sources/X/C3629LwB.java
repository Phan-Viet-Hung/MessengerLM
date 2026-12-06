package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3629LwB extends 1NX {
    public static final 1Rt A0B;
    public static final 1Rt A0C;
    public FbUserSession A00;
    public MD9 A01;
    public MigColorScheme A02;
    public List A03;
    public List A04;
    public Locale A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;

    static {
        20X r2 = 1Rt.A02;
        A0B = 2H1.A0U(r2, Fv5.A0m());
        A0C = Fv6.A0O(r2, 2J6.A08());
    }

    private final 2IP A03(65P r43, 1Rt r44, int i, int i2) {
        2JS r36 = 2JS.A04;
        2JR r37 = 2JR.A03;
        1Rt r32 = 2H1.A0U(r44, Fv5.A0p());
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r43, i);
        20V r12 = 20V.A06;
        2QF r10 = 2QF.A0B;
        MigColorScheme migColorScheme = this.A02;
        2Qs r8 = 2Qs.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        5dD r5 = 1VA.A03;
        2QN r9 = 2QN.A04;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r5, (5nA) null, (1Rt) null, r8, r9, r10, (5Dq) null, r12, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        String strA0I2 = 2ZT.A0I(r43, i2);
        20V r13 = 20V.A02;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r5, (5nA) null, 2H1.A0S(1Rt.A02, Fv8.A0l()), r8, r9, 2QF.A0D, (5Dq) null, r13, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        return new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2IP A04(MigColorScheme migColorScheme) {
        20X r1 = 1Rt.A02;
        1Rt r2 = 2H1.A0U(r1, Fv5.A0o());
        ArrayList arrayListA0z = 001.A0z();
        Fv4.A1J(2QL.A01(r1), migColorScheme, arrayListA0z, 0);
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final GWY A05() {
        MigColorScheme migColorScheme = this.A02;
        return new GWY(2H1.A0V(2QL.A01(1Rt.A02), 1S9.A07(2QH.A06)), 2HT.A02, migColorScheme, 2JR.A03, (Float) null);
    }

    private final 2QO A06(CharSequence charSequence) {
        20V r10 = 20V.A03;
        2QF r8 = 2QF.A0D;
        MigColorScheme migColorScheme = this.A02;
        1Rt r5 = 2H1.A0u(2QL.A01(1Rt.A02), Fv6.A0u(30), Fv5.A0m(), Fv5.A0u());
        return new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r5, (2Qs) null, 2QN.A04, r8, (5Dq) null, r10, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false);
    }

    public static final C2936Lky A07(1Rt r18, 2lj r19, C2444LcB c2444LcB, MigColorScheme migColorScheme, Locale locale, Function1 function1, boolean z) {
        ArrayList arrayListA0z = 001.A0z();
        C1664L9f c1664L9fA03 = C1664L9f.A03(c2444LcB, function1, 5);
        18m.A0r(1, c2444LcB, migColorScheme, locale);
        C3102Lne c3102Lne = new C3102Lne();
        c3102Lne.A00 = c2444LcB;
        c3102Lne.A01 = migColorScheme;
        c3102Lne.A02 = locale;
        c3102Lne.A07 = false;
        c3102Lne.A05 = false;
        c3102Lne.A08 = z;
        c3102Lne.A06 = true;
        c3102Lne.A04 = null;
        c3102Lne.A03 = c1664L9fA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3102Lne);
        2IP r8 = new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        String strA0b = 0SF.A0b("match:", c2444LcB.A0E);
        C1664L9f c1664L9fA04 = C1664L9f.A03(c2444LcB, function1, 6);
        csz.A0g(r19);
        C2936Lky c2936Lky = new C2936Lky();
        c2936Lky.A00 = r8;
        c2936Lky.A03 = strA0b;
        c2936Lky.A02 = migColorScheme;
        c2936Lky.A01 = r19;
        c2936Lky.A04 = c1664L9fA04;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2936Lky;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:111:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x024e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0256  */
    /* JADX WARN: Code duplicated, block: B:62:0x0272  */
    /* JADX WARN: Code duplicated, block: B:64:0x027a  */
    /* JADX WARN: Code duplicated, block: B:68:0x02a3  */
    public 1Jx render(2Gk r63) throws 0S4 {
        FbUserSession fbUserSession;
        boolean z;
        List list;
        int i;
        int i2;
        List list2;
        int i3;
        int i4;
        MigColorScheme migColorScheme;
        2IP r0;
        csz.A0q(r63, 0);
        r63.A09(-1376026972, 0);
        try {
            2lj r14 = (2lj) L75.A02(r63, new Object[0], 125);
            r63.A07();
            r63.A09(-1376026971, 0);
            List list3 = this.A03;
            Locale locale = this.A05;
            02y r1 = (02y) C1664L9f.A02(r63, this, new Object[]{list3, locale}, 9);
            r63.A07();
            List list4 = (List) r1.first;
            List list5 = (List) r1.second;
            int i5 = 0;
            MD9 md9 = this.A01;
            if (md9 == null || (fbUserSession = this.A00) == null) {
                boolean z2 = this.A09;
                if (!z2 && list3.isEmpty()) {
                    return A03(r63, 2H1.A00(1Rt.A02), 2132040564, 2132040563);
                }
                20X r50 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                if (z2) {
                    arrayListA0z.add(A05());
                } else {
                    if (!list3.isEmpty()) {
                        1Rt r52 = A0B;
                        ArrayList arrayListA0z2 = 001.A0z();
                        String strA0I = 2ZT.A0I(r63, 2132040565);
                        MigColorScheme migColorScheme2 = this.A02;
                        20V r30 = 20V.A0C;
                        2QF r28 = 2QF.A0D;
                        arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0j(2QL.A01(r50), 1S9.A07(2QH.A04), 1S9.A07(2QH.A07)), (2Qs) null, 2QN.A04, r28, (5Dq) null, r30, migColorScheme2, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        arrayListA0z.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    }
                    for (Object obj : list3) {
                        int i6 = i5 + 1;
                        if (i5 >= 0) {
                            MigColorScheme migColorScheme3 = this.A02;
                            boolean z3 = this.A0A;
                            arrayListA0z.add(A07(A0C, r14, (C2444LcB) obj, migColorScheme3, locale, this.A06, z3));
                            if (i5 < 18k.A0C(list3)) {
                                1Rt r5 = A0B;
                                ArrayList arrayListA0z3 = 001.A0z();
                                Fv4.A1J(2QL.A01(r50), migColorScheme3, arrayListA0z3, 0);
                                arrayListA0z.add(Fv5.A0d(r5, arrayListA0z3, false));
                            }
                            i5 = i6;
                        }
                    }
                }
                return new 1Ro(new 2IP(r50, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (1Rt) null, (9B0) null, (fum) null, (Function3) null, 65530, false, true, false, false, false);
            }
            if (md9 == MD9.TEAMS) {
                z = true;
                list = this.A04;
            } else {
                z = false;
                list = this.A03;
            }
            boolean zIsEmpty = list.isEmpty();
            20X r3 = 1Rt.A02;
            1Rt r38 = 20Y.A0c(2H1.A00(r3), true);
            1Rz r8 = Fv3.A0a();
            EnumEntries enumEntries = MD9.A00;
            ArrayList arrayListA02 = 39B.A02(enumEntries);
            Iterator it = enumEntries.iterator();
            while (it.hasNext()) {
                arrayListA02.add(2ZT.A0I(r63, ((MD9) it.next()).labelRes));
            }
            ImmutableList immutableListA00 = AbstractC4485MRk.A00(arrayListA02);
            r8.A00(new AU1(fbUserSession, (1Pz) null, 2QL.A01(r3), 2As.A04, (7HL) null, this.A02, ARd.A03, new C5796Mvg(this, 2), immutableListA00, md9.ordinal(), true, false, false, false, false, false, false));
            boolean z4 = this.A09;
            if (z4 || !zIsEmpty) {
                1Rt r22 = 2QL.A0Q(r3, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                1Rz r9 = Fv3.A0a();
                if (z4) {
                    r9.A00(A05());
                } else if (z) {
                    List list6 = this.A04;
                    int i7 = 0;
                    for (Object obj2 : list6) {
                        int i8 = i7 + 1;
                        if (i7 >= 0) {
                            C2453LcK c2453LcK = (C2453LcK) obj2;
                            MigColorScheme migColorScheme4 = this.A02;
                            Locale locale2 = this.A05;
                            boolean z5 = this.A0A;
                            C1664L9f c1664L9fA03 = C1664L9f.A03(c2453LcK, this, 7);
                            csz.A0q(c2453LcK, 0);
                            csz.A0q(migColorScheme4, 1);
                            csz.A0q(locale2, 2);
                            C3081LnJ c3081LnJ = new C3081LnJ();
                            c3081LnJ.A00 = c2453LcK;
                            c3081LnJ.A01 = migColorScheme4;
                            c3081LnJ.A02 = locale2;
                            c3081LnJ.A05 = false;
                            c3081LnJ.A07 = false;
                            c3081LnJ.A06 = z5;
                            c3081LnJ.A04 = null;
                            c3081LnJ.A03 = c1664L9fA03;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String strA0b = 0SF.A0b("team:", c2453LcK.A03);
                            C1664L9f c1664L9fA04 = C1664L9f.A03(c2453LcK, this, 8);
                            csz.A0g(r14);
                            C2936Lky c2936Lky = new C2936Lky();
                            c2936Lky.A00 = c3081LnJ;
                            c2936Lky.A03 = strA0b;
                            c2936Lky.A02 = migColorScheme4;
                            c2936Lky.A01 = r14;
                            c2936Lky.A04 = c1664L9fA04;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r9.A00(c2936Lky);
                            if (i7 < 18k.A0C(list6)) {
                                1Rt r24 = 2H1.A0T(r3, Fv6.A0u(76));
                                ArrayList arrayListA0z4 = 001.A0z();
                                Fv4.A1J(2QL.A01(r3), migColorScheme4, arrayListA0z4, 0);
                                r9.A00(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                            }
                            i7 = i8;
                        }
                    }
                } else if (list4.isEmpty()) {
                    i = 0;
                    for (Object obj3 : list5) {
                        i2 = i + 1;
                        if (i >= 0) {
                            02y r6 = (02y) obj3;
                            String str = (String) r6.first;
                            list2 = (List) r6.second;
                            r9.A00(A06(str));
                            i3 = 0;
                            for (Object obj4 : list2) {
                                i4 = i3 + 1;
                                if (i3 >= 0) {
                                    migColorScheme = this.A02;
                                    r9.A00(A07(r3, r14, (C2444LcB) obj4, migColorScheme, this.A05, this.A06, this.A0A));
                                    if (i3 >= 18k.A0C(list2)) {
                                        r9.A00(A04(migColorScheme));
                                    } else {
                                        r9.A00(A04(migColorScheme));
                                    }
                                    i3 = i4;
                                }
                            }
                            i = i2;
                        }
                    }
                } else {
                    r9.A00(A06(2ZT.A0I(r63, 2132040520)));
                    int i9 = 0;
                    for (Object obj5 : list4) {
                        int i10 = i9 + 1;
                        if (i9 >= 0) {
                            MigColorScheme migColorScheme5 = this.A02;
                            r9.A00(A07(r3, r14, (C2444LcB) obj5, migColorScheme5, this.A05, this.A06, this.A0A));
                            if (i9 < 18k.A0C(list4) || !list5.isEmpty()) {
                                r9.A00(A04(migColorScheme5));
                            }
                            i9 = i10;
                        }
                    }
                    i = 0;
                    while (r18.hasNext()) {
                        i2 = i + 1;
                        if (i >= 0) {
                            02y r7 = (02y) obj3;
                            String str2 = (String) r7.first;
                            list2 = (List) r7.second;
                            r9.A00(A06(str2));
                            i3 = 0;
                            while (r16.hasNext()) {
                                i4 = i3 + 1;
                                if (i3 >= 0) {
                                    migColorScheme = this.A02;
                                    r9.A00(A07(r3, r14, (C2444LcB) obj4, migColorScheme, this.A05, this.A06, this.A0A));
                                    if (i3 >= 18k.A0C(list2) || i < 18k.A0C(list5)) {
                                        r9.A00(A04(migColorScheme));
                                    }
                                    i3 = i4;
                                }
                            }
                            i = i2;
                        }
                    }
                }
                r0 = new 1Ro(new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false), r22, (9B0) null, (fum) null, (Function3) null, 32762, false, true, false, false, false);
            } else {
                int i11 = 2132040564;
                int i12 = 2132040563;
                if (z) {
                    i11 = 2132040568;
                    i12 = 2132040567;
                }
                r0 = A03(r63, 2QL.A0Q(r3, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), i11, i12);
            }
            return new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r0, r8), false);
            3Bc.A0L();
            throw 0S4.createAndThrow();
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
