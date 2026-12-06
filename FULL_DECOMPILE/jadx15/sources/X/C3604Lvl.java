package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3604Lvl extends 1NX {
    public static final 2Qp A0K;
    public static final 2Qp A0L;
    public static final 2sW A0M;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public FbUserSession A04;
    public MigColorScheme A05;
    public C5326MmW A06;
    public User A07;
    public String A08;
    public String A09;
    public List A0A;
    public List A0B;
    public Function0 A0C;
    public Function0 A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    static {
        2Qr r0 = new 2Qr(2Qp.A0i);
        2Qt r3 = 2Qt.A01;
        r0.A08(r3);
        8f6 r1 = 8f6.A05;
        A0L = Fv3.A0J(r0, r1);
        2Qr r2 = new 2Qr(2Qp.A0i);
        r2.A08(r3);
        r2.A0M = r1;
        r2.A03(2132607465);
        r2.A0F = r3;
        r2.A0a = true;
        r2.A01(2132607465);
        r2.A0E = r3;
        r2.A0Y = true;
        r2.A01 = 150;
        A0K = Fv3.A0I(r2);
        A0M = new 2sW(4.0f, 8.0f, 20.0f, 100.0f, 5.5f, 24, 124, 36, 48, 80);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    private final 1Jx A03(65P r24, float f) {
        8fb r2;
        2Qp r1;
        PicSquareUrlWithSize picSquareUrlWithSizeA00;
        String str;
        String str2 = this.A09;
        if (str2 == null) {
            C5326MmW c5326MmW = this.A06;
            2sW r6 = f > 100.0f ? A0M : 2sV.A00;
            User user = this.A07;
            UserKey userKey = user.A0p;
            MigColorScheme migColorScheme = this.A05;
            FbUserSession fbUserSession = this.A04;
            PicSquare picSquareA03 = user.A03();
            1Rt r4 = 2QL.A04(1Rt.A02);
            if (c5326MmW != null) {
                r4 = 2QR.A04(r4, C6611NOi.A03(c5326MmW, 25));
            }
            2qm r8 = 2qm.A09;
            return new 3HB(fbUserSession, (5nA) null, r4, (5bq) null, r6, (2sZ) null, r8, r8, 2sY.A05, migColorScheme, userKey, picSquareA03, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, 0, false, false, false);
        }
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str2);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        190.A03(98874);
        FbUserSession fbUserSession2 = this.A04;
        Object objA0y = AbstractC1600L6t.A0y();
        csz.A0n(fbUserSession2);
        csz.A0q(objA0y, 1);
        if (objA0y == 0ry.A05 && 18k.A1Y(1B2.A06(), 72342728331440238L)) {
            float fA00 = 18m.A00(Fv3.A05(r24));
            PicSquare picSquareA04 = this.A07.A03();
            if (picSquareA04 == null || (picSquareUrlWithSizeA00 = picSquareA04.A00((int) (fA00 * 40.0f))) == null || (str = picSquareUrlWithSizeA00.url) == null || str.equals(str2)) {
                r2 = 8f3.A01(uriA04);
            } else {
                Uri uriA05 = null;
                try {
                    uriA05 = 09E.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                if (uriA05 != null) {
                    r2 = 8f3.A05(8f3.A01(uriA05), new 8sj(new Fqo[]{8f3.A01(uriA04), 8f3.A01(uriA05)}));
                } else {
                    r2 = 8f3.A01(uriA04);
                }
            }
            r1 = A0K;
        } else {
            r2 = 8f3.A01(uriA04);
            r1 = A0L;
        }
        8f2 r3 = AbstractC1601L6u.A0J(r24);
        r3.A28(C3620Lw1.A0c);
        r3.A27(r2);
        r3.A26(r1);
        r3.A0S(f);
        r3.A0f(f);
        C5326MmW c5326MmW2 = this.A06;
        if (c5326MmW2 != null) {
            r3.A25(new L8A(c5326MmW2, 9));
        }
        return Fv5.A0C(r3);
    }

    public static final C3349Lrd A04(1PX r6, 1Rt r7, C3604Lvl c3604Lvl, List list) {
        1Rt r1 = r7;
        long j = c3604Lvl.A02;
        int i = c3604Lvl.A00;
        if (r6 != null) {
            r1 = r7.A00(5H5.A00(r6, 1Rt.A02));
        }
        return new C3349Lrd(r1, list, i, j, false);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:18:0x00b9  */
    public 1Jx render(2Gk r81) {
        boolean z;
        boolean z2;
        C3349Lrd c3349LrdA04;
        csz.A0q(r81, 0);
        0ry r4 = (0ry) AbstractC1600L6t.A0y();
        float fA03 = C3620Lw1.A03(this.A04, r4);
        190.A03(98874);
        boolean zA1Y = 18k.A1Y(1B2.A06(), r4 == 0ry.A05 ? 72342728329736284L : 72342522174516615L);
        1PS r5 = r81.A0D;
        float fA00 = 18m.A00(r5.A0B);
        float f = fA03 + 8.0f;
        float f2 = f + 32.0f;
        int iA01 = Fv5.A01(1js.A15, r5);
        r81.A09(1290470084, 0);
        try {
            Float fValueOf = Float.valueOf(fA00);
            Float fValueOf2 = Float.valueOf(fA03);
            Boolean boolValueOf = Boolean.valueOf(zA1Y);
            Drawable drawableA06 = Fv6.A06(r81, new NKl(fA00, fA03, zA1Y), new Object[]{fValueOf, fValueOf2, boolValueOf});
            r81.A09(1290470085, 0);
            Drawable drawableA07 = Fv6.A07(r81, C6565NMn.A00(this, 22, zA1Y), new Object[]{fValueOf, Boolean.valueOf(this.A0I), boolValueOf});
            r81.A09(1290470086, 0);
            Drawable drawableA08 = Fv6.A07(r81, new YSt(fA00, iA01, 1, zA1Y), new Object[]{fValueOf, Integer.valueOf(iA01), boolValueOf});
            boolean z3 = this.A0G;
            if (z3 && !this.A0A.isEmpty()) {
                z = this.A0F ? false : true;
            }
            r81.A09(1290470087, 0);
            List list = this.A0A;
            boolean z4 = this.A0E;
            int i = this.A01;
            List list2 = this.A0B;
            String str = this.A08;
            Interpolator interpolator = AbstractC5194MjW.A00;
            csz.A0q(list, 1);
            csz.A0q(list2, 6);
            r81.A09(-1032102981, 0);
            try {
                1PX r20 = 4qk.A01(r81, Float.valueOf(0.5813953f));
                r81.A07();
                r81.A09(-1032102980, 0);
                Float fValueOf3 = Float.valueOf(0.0f);
                1PX r15 = 4qk.A01(r81, fValueOf3);
                r81.A07();
                r81.A09(-1032102979, 0);
                1PX r13 = 4qk.A01(r81, fValueOf3);
                r81.A07();
                r81.A09(-1032102978, 0);
                2np r19 = 2nn.A00(r81, L7B.A06(18));
                r81.A07();
                r81.A09(-1032102977, 0);
                2np r44 = 2nn.A00(r81, L7B.A06(15));
                r81.A07();
                r81.A09(-1032102976, 0);
                2np r18 = 2nn.A00(r81, L7B.A06(12));
                r81.A07();
                r81.A09(-1032102975, 0);
                C6559NMh c6559NMhA02 = C6559NMh.A02(list, 46);
                Object[] objArr = 1OA.A00;
                2Vu r17 = 2Vk.A01(r81, c6559NMhA02, objArr);
                r81.A07();
                r81.A09(-1032102974, 0);
                2Vu r45 = 2Vk.A01(r81, L7B.A06(19), objArr);
                r81.A07();
                r81.A09(-1032102973, 0);
                2Vu r46 = 2Vk.A01(r81, L7B.A06(13), objArr);
                r81.A07();
                r81.A09(-1032102972, 0);
                2np r36 = 2nn.A00(r81, L7B.A06(17));
                r81.A07();
                r81.A09(-1930421260, 0);
                2np r37 = 2nn.A00(r81, L7B.A06(16));
                r81.A07();
                r81.A09(-1930421259, 0);
                2np r38 = 2nn.A00(r81, new NMB(i, 11));
                r81.A07();
                r81.A09(-1930421258, 0);
                2np r39 = 2nn.A00(r81, C6559NMh.A02(list2, 48));
                r81.A07();
                r81.A09(-1930421257, 0);
                2np r40 = 2nn.A00(r81, new C6508NKh(str, 4));
                r81.A07();
                r81.A09(-1930421256, 0);
                2np r43 = 2nn.A00(r81, L7B.A06(14));
                r81.A07();
                r81.A09(-1930421255, 0);
                MKC mkc = (MKC) 2Gp.A00(r81, C6559NMh.A02(list, 47), new Object[0]);
                r81.A07();
                if (!csz.areEqual(mkc.A00, list)) {
                    mkc.A01 = mkc.A00;
                    mkc.A00 = list;
                }
                List list3 = mkc.A01;
                r81.A09(-1930421254, 0);
                1PX r10 = 4qk.A01(r81, fValueOf3);
                r81.A07();
                r81.A09(-1930421253, 0);
                1PX r8 = 4qk.A01(r81, Float.valueOf(1.0f));
                r81.A07();
                r81.A09(-1930421252, 0);
                Unit unit = Unit.INSTANCE;
                2Vw.A00(r81, C6559NMh.A02(r19, 42), new Object[]{unit});
                r81.A07();
                r81.A09(-1930421251, 0);
                Object value = r46.getValue();
                Boolean boolValueOf2 = Boolean.valueOf(z3);
                Boolean boolValueOf3 = Boolean.valueOf(z);
                Boolean boolValueOf4 = Boolean.valueOf(z4);
                Integer numValueOf = Integer.valueOf(i);
                2Vw.A00(r81, new NM2(r10, r8, r37, r38, r39, r40, r36, r46, mkc, str, list3, list, list2, i, z3, z, z4), new Object[]{list, value, boolValueOf2, boolValueOf3, boolValueOf4, numValueOf, list2, str});
                r81.A07();
                r81.A09(-1930421229, 0);
                2Vw.A00(r81, new NM7(r20, r15, r13, r36, r37, r38, r39, r40, r18, r19, r43, r44, r45, r46, r17, str, list, list2, i, z, z4), new Object[]{list, boolValueOf3, boolValueOf2, numValueOf, list2, str, boolValueOf4});
                r81.A07();
                r81.A09(-1930421228, 0);
                2Vw.A00(r81, new C1633L8a(7, r15, r46, r18, r20, r13, r44, r45, r19), new Object[]{r45.getValue(), r17.getValue()});
                List list4 = (List) Fv4.A0i(r81, r17);
                List list5 = (List) r45.getValue();
                boolean zA1X = 4HX.A1X(r46);
                csz.A0q(r20, 0);
                csz.A0q(r15, 1);
                csz.A0q(r13, 2);
                csz.A0q(r10, 3);
                csz.A0q(r8, 4);
                csz.A0q(list4, 5);
                csz.A0l(list3);
                csz.A0m(r18);
                Lc6 lc6 = new Lc6();
                lc6.A01 = r20;
                lc6.A00 = r15;
                lc6.A04 = r13;
                lc6.A03 = r10;
                lc6.A02 = r8;
                lc6.A06 = list4;
                lc6.A08 = list5;
                lc6.A09 = zA1X;
                lc6.A07 = list3;
                lc6.A05 = r18;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                20X r6 = Fv3.A0R(r81);
                1Rt r3 = 2QL.A06(r6);
                long j = this.A02;
                1Rt r11 = Fv5.A0W(r3, j);
                1Rt r12 = r11.A00(Fv8.A0V(r6, 2J6.A0c(50.0f)));
                2JR r28 = 2JR.A03;
                2JS r14 = 2JS.A04;
                1Rt r16 = 20Y.A0c(2QL.A0R(Fv5.A0W(r6, j), r14), false);
                if (this.A0C != null) {
                    r16 = C6611NOi.A01(r16, this, 24);
                }
                ArrayList arrayListA0z = 001.A0z();
                if (z && z4) {
                    List list6 = lc6.A06;
                    if (list6.isEmpty()) {
                        list6 = list;
                    }
                    1Rt r7 = 2QL.A06(r6);
                    long jA0c = 2J6.A0c(300.0f);
                    1Rt r33 = AbstractC1601L6u.A0S(lc6.A00, Fv4.A0N(lc6.A01, 3FT.A01(20Y.A0c(2QL.A0R(Fv5.A0W(r7, jA0c), r14), false), new C5916Mxd(lc6), new Object[]{unit})));
                    ArrayList arrayListA0z2 = 001.A0z();
                    if (this.A0H) {
                        int i2 = this.A00;
                        boolean z5 = lc6.A09;
                        csz.A0q(list6, 0);
                        C2864Ljo c2864Ljo = new C2864Ljo();
                        c2864Ljo.A02 = list6;
                        c2864Ljo.A01 = jA0c;
                        c2864Ljo.A00 = i2;
                        c2864Ljo.A03 = z5;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z2.add(c2864Ljo);
                    } else {
                        if (lc6.A09) {
                            c3349LrdA04 = A04(null, r12, this, list6);
                        } else {
                            arrayListA0z2.add(A04(lc6.A03, r12, this, lc6.A07));
                            c3349LrdA04 = A04(lc6.A02, r12, this, list6);
                        }
                        arrayListA0z2.add(c3349LrdA04);
                    }
                    arrayListA0z.add(new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    List list7 = lc6.A08;
                    if (list7 != null) {
                        1Rt r34 = AbstractC1601L6u.A0S(lc6.A04, 20Y.A0c(2QL.A0R(Fv5.A0W(2QL.A06(r6), jA0c), r14), false));
                        ArrayList arrayListA0z3 = 001.A0z();
                        arrayListA0z3.add(A04(null, r12, this, list7));
                        arrayListA0z.add(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                    }
                } else if (this.A0H) {
                    1Rt r9 = 2QL.A06(r6);
                    long jA0c2 = 2J6.A0c(300.0f);
                    1Rt r35 = 2QL.A0R(Fv5.A0W(r9, jA0c2), r14);
                    ArrayList arrayListA0z4 = 001.A0z();
                    int i3 = this.A00;
                    C2864Ljo c2864Ljo2 = new C2864Ljo();
                    c2864Ljo2.A02 = list;
                    c2864Ljo2.A01 = jA0c2;
                    c2864Ljo2.A00 = i3;
                    c2864Ljo2.A03 = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z4.add(c2864Ljo2);
                    arrayListA0z.add(new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                } else if (!z3 || list.isEmpty()) {
                    int i4 = this.A00;
                    if (!z3) {
                        z2 = this.A0J;
                    }
                    arrayListA0z.add(new C3349Lrd(r11, list, i4, j, z2));
                } else {
                    arrayListA0z.add(new C3349Lrd(r11.A00(5H5.A00(lc6.A03, r6)), lc6.A07, this.A00, this.A02, false));
                    arrayListA0z.add(new C3349Lrd(r11.A00(5H5.A00(lc6.A02, r6)), list, this.A00, this.A02, false));
                }
                if (zA1Y) {
                    1Rt r21 = Fv5.A0W(r6, Fv3.A03(f2));
                    if (drawableA06 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    1Rt r310 = 20Y.A02(drawableA06, r21);
                    ArrayList arrayListA0z5 = 001.A0z();
                    1Rt r22 = Fv5.A0W(r6, Fv3.A03(f));
                    if (drawableA07 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    1Rt r110 = 20Y.A02(drawableA07, r22);
                    ArrayList arrayListA0z6 = 001.A0z();
                    1Rt r23 = Fv5.A0W(r6, this.A03);
                    if (drawableA08 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    1Rt r24 = 20Y.A03(drawableA08, r23);
                    Function0 function0 = this.A0D;
                    if (function0 != null) {
                        r24 = 2QR.A01(r24, C6611NOi.A03(function0, 26));
                    }
                    ArrayList arrayListA0z7 = 001.A0z();
                    arrayListA0z7.add(A03(r81, fA03));
                    arrayListA0z6.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r28, (5tT) null, (String) null, arrayListA0z7, false));
                    arrayListA0z5.add(new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, r14, r28, (5tT) null, (String) null, arrayListA0z6, false));
                    arrayListA0z.add(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, r14, r28, (5tT) null, (String) null, arrayListA0z5, false));
                } else {
                    1Rt r25 = Fv5.A0W(r6, this.A03);
                    Function0 function1 = this.A0D;
                    if (function1 != null) {
                        r25 = 2QR.A01(r25, C6611NOi.A03(function1, 26));
                    }
                    ArrayList arrayListA0z8 = 001.A0z();
                    arrayListA0z8.add(A03(r81, fA03));
                    arrayListA0z.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r28, (5tT) null, (String) null, arrayListA0z8, false));
                }
                return new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, r14, r28, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r81.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r81.A07();
            throw th2;
        }
    }
}
