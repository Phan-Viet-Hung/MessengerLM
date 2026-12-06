package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lpe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3226Lpe extends 1NX {
    public static final long A01;
    public static final long A02;
    public static final long A03;
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final long A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public static final long A0I;
    public static final long A0J;
    public static final long A0K;
    public static final long A0L;
    public static final long A0M;
    public static final long A0N;
    public static final long A0O;
    public static final long A0P;
    public static final long A0Q;
    public static final long A0R;
    public LDD A00;

    static {
        long jA0G = 2J6.A0G();
        A09 = jA0G;
        A0A = 2J6.A0K();
        A0B = jA0G;
        A0C = AbstractC1603L6w.A07();
        long jA0J = 2J6.A0J();
        A0D = jA0J;
        long jA07 = 2J6.A07();
        A0E = jA07;
        A04 = jA0G;
        long jA0E = 2J6.A0E();
        A05 = jA0E;
        A06 = 2J6.A0d(480);
        A02 = jA0G;
        A03 = jA07;
        A01 = 2J6.A0L();
        A0P = 2J6.A0d(104);
        A0Q = jA0J;
        long jA09 = 2J6.A09();
        A0O = jA09;
        A0R = 2J6.A0d(100);
        A0G = 2J6.A0d(80);
        A0F = jA0E;
        A0M = jA07;
        A0H = jA0G;
        long jA06 = 2J6.A06();
        A0L = jA06;
        A0K = jA06;
        A0N = jA07;
        A0J = jA09;
        A0I = 2J6.A0M();
        A07 = 2J6.A0A();
        A08 = jA0G;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:44:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:64:0x043d A[PHI: r24
      0x043d: PHI (r24v4 boolean) = (r24v2 boolean), (r24v5 boolean) binds: [B:45:0x02e3, B:43:0x02df] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r117) throws 0S4 {
        TlG tlG;
        MGY mgy;
        boolean z;
        long j;
        2IP tlG2;
        int iIntValue;
        boolean z2 = false;
        csz.A0q(r117, 0);
        r117.A09(-747359385, 0);
        try {
            C4827McJ c4827McJ = (C4827McJ) 4a9.A01(r117, this.A00.A0B);
            r117.A07();
            r117.A09(-747359384, 0);
            boolean z3 = true;
            Unit unit = Unit.INSTANCE;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r117, C1618L7l.A04(r117, 1), new Object[]{unit});
            r117.A09(-747359383, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r117, C1618L7l.A04(r117, 2), new Object[]{unit});
            List list = c4827McJ.A06;
            boolean zA1T = ANS.A1T(list.size(), 1);
            r117.A09(-747359382, 0);
            62i r47 = AbstractC1601L6u.A0b(r117);
            r117.A09(-747359381, 0);
            2Vu r15 = C6567NMp.A03(r117, 39);
            r117.A09(-747359380, 0);
            Object value = r15.getValue();
            int i = c4827McJ.A00;
            1Jx r8 = null;
            2nS.A00(r117, new Hg1(r15, r47, c4827McJ, (5Bx) null, 7, zA1T), new Object[]{value, Integer.valueOf(i)});
            r117.A07();
            r117.A09(-747359379, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A00(r117, C1618L7l.A04(r117, 3), new Object[]{unit});
            20X r3 = 1Rt.A02;
            1Rt r106 = 2QR.A01(Fv5.A0T(r3, 100.0f), C1612L7f.A03(this, 68));
            ArrayList arrayListA0z = 001.A0z();
            2JS r33 = 2JS.A04;
            2JR r82 = 2JR.A03;
            1Rt r37 = 2QL.A0Q(r3, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            boolean z4 = c4827McJ.A08;
            String str = c4827McJ.A03;
            boolean z5 = c4827McJ.A07;
            Integer num = c4827McJ.A02;
            Integer num2 = c4827McJ.A01;
            float fIntValue = (num == null || num2 == null || (iIntValue = num2.intValue()) <= 0) ? 1.0f : num.intValue() / iIntValue;
            1Rt r17 = 2H1.A0A(Fv6.A0O(r3, A05), A06);
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r77 = 20Y.A02(z4 ? drawableA01 : null, AbstractC1604L6x.A0I(r3, 100.0f, fIntValue));
            ArrayList arrayListA0z4 = 001.A0z();
            if (z4) {
                tlG = new C3673Lwt(new ed4((Uri) null, ImageView.ScaleType.FIT_CENTER, 2QL.A0R(Fv4.A0S(r3, A01), r33), 2131951884, (Integer) null, (Integer) null));
            } else if (z5) {
                tlG = new C3478Lti(r8, Fv5.A0Q(r3, 100.0f), str, str, r8, r8, r8, 15732, 0L, A04, z3, z2, z2, z2);
                AjZ.A00(tlG, str);
            } else {
                tlG = new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.FIT_CENTER, (InterfaceC6733NTb) null, 8f6.A00(Fv3.A00(r117, A04)), 8f3.A04(str, (java.util.Map) null), (5Tr) null, (1Rt) null, "AiMediaComponent", 0, false, true, true, false);
            }
            arrayListA0z4.add(tlG);
            arrayListA0z3.add(new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, r33, r82, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r33, r82, (5tT) null, (String) null, arrayListA0z3, false));
            boolean z6 = !z4;
            MGY mgy2 = z6 ? MGY.A2d : MGY.A1M;
            1Rt r6 = ANS.A0P(2H1.A09(20Y.A02(drawableA00, r3), A0A), A0B);
            long j2 = A02;
            1S9 r4 = 1S9.A06(j2);
            long j3 = A03;
            1Rt r71 = 2QL.A0R(Fv6.A0e(r6, r4, j3), r33);
            ArrayList arrayListA0z5 = 001.A0z();
            AbstractC1601L6u.A1R(Fv6.A0X(Fv5.A0W(r3, A0D), A0C), 7HS.A22, AbstractC5346Mmq.A0N(r117, mgy2, null), arrayListA0z5);
            arrayListA0z5.add(new C3489Ltt(null, null, Fv6.A0V(r3, A0E), 1QN.A07, null, 1RT.A03, mgy2, MGV.A03, GqK.A00, 2ZT.A0I(r117, 2132029164), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            2JV r5 = new 2JV(r71, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
            Integer num3 = 0Rv.A01;
            arrayListA0z2.add(AbstractC1600L6t.A0c(r5, 20Y.A0e(r3, z6), new Y8J(num3, num3, num3), C1612L7f.A03(this, 67), null));
            MGY mgy3 = null;
            arrayListA0z.add(new 2IP(r37, (1S9) null, (1S9) null, r33, (2JS) null, r82, (5tT) null, (String) null, arrayListA0z2, false));
            if (zA1T) {
                1Rt r96 = Fv6.A0c(AbstractC1601L6u.A0U(r3, A0P), 1S9.A06(A0Q), A0O);
                ArrayList arrayListA0z6 = 001.A0z();
                8ej r38 = 8ei.A00(r117, (1S9) null, 1S9.A06(A0M), (1S9) null, (1S9) null);
                long j4 = A0G;
                1Rt r42 = Fv6.A0O(AbstractC1601L6u.A0U(r3, j4), A0H);
                L7G l7gA03 = L7G.A03(r15, 169);
                long jA07 = ANS.A07();
                1PS r13 = r117.A0D;
                04s r1 = r13.A03.A01;
                XTE xte = r1.A06;
                boolean z7 = r1.A0O;
                boolean z8 = r1.A0g;
                Integer num4 = 0Rv.A00;
                8ek r7 = Fv3.A0b(r13);
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    M7D m7d = (M7D) obj;
                    String strA0D = 0SF.A0D(i2, "_", m7d.A05);
                    boolean zA0q = 002.A0q(i2, i);
                    C1664L9f c1664L9fA03 = C1664L9f.A03(m7d, this, 138);
                    L7X l7xA00 = L7X.A00(this, i2, 32);
                    if (zA0q) {
                        z = true;
                        if (z6) {
                            z = false;
                            if (zA0q) {
                                j = A0J;
                            } else {
                                j = A0F;
                            }
                        } else {
                            j = A0J;
                        }
                    } else {
                        z = false;
                        if (zA0q) {
                            j = A0F;
                        } else {
                            j = A0J;
                        }
                    }
                    float fFzs = r7.Fzs(j);
                    1Rt r0 = 2H1.A09(2H1.A0E(r3, A0R), j4);
                    1Rt r84 = 2QR.A01(20Y.A0T(20Y.A0e(Fv6.A0X(20Y.A02(zA0q ? drawableA02 : null, r0), zA0q ? A0N : jA07), z6), new C6604NOb(14, c1664L9fA03, z6)), C1612L7f.A03(l7xA00, 69));
                    ArrayList arrayListA0z7 = 001.A0z();
                    if (z) {
                        1S9 r67 = 1S9.A06(A0J);
                        Float fValueOf = Float.valueOf(100.0f);
                        tlG2 = new C3432Lsy(null, r67, null, null, null, fValueOf, fValueOf, num4, 0);
                    } else if (!m7d.A06) {
                        tlG2 = new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A00(fFzs), 8f3.A04(m7d.A05, (java.util.Map) null), (5Tr) null, Fv5.A0Q(r3, 100.0f), "AiMediaComponent_Thumbnail", 0, false, true, false, false);
                    } else if (zA0q) {
                        GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                        MGY mgy4 = MGY.A1g;
                        AbstractC5346Mmq.A0O(gradientDrawableA08, r7, mgy4);
                        gradientDrawableA08.setCornerRadius(fFzs);
                        GradientDrawable gradientDrawableA09 = Fv4.A08(1);
                        AbstractC5346Mmq.A0O(gradientDrawableA09, r7, mgy4);
                        1Rt r86 = 20Y.A02(gradientDrawableA08, Fv5.A0Q(r3, 100.0f));
                        ArrayList arrayListA0z8 = 001.A0z();
                        1Rt r66 = AbstractC1602L6v.A0Z(gradientDrawableA09, r3, A07);
                        ArrayList arrayListA0z9 = 001.A0z();
                        AbstractC1601L6u.A1R(Fv4.A0S(r3, A08), 7HS.A1g, AbstractC5346Mmq.A0N(r7, MGY.A06, null), arrayListA0z9);
                        arrayListA0z8.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, r33, r82, (5tT) null, (String) null, arrayListA0z9, false));
                        tlG2 = new 2IP(r86, (1S9) null, (1S9) null, (2JS) null, r33, r82, (5tT) null, (String) null, arrayListA0z8, false);
                    } else {
                        String str2 = m7d.A05;
                        tlG2 = new C3478Lti(r8, Fv5.A0Q(r3, 100.0f), str2, str2, r8, r8, r8, 15700, 0L, A0F, z3, z2, z2, z2);
                    }
                    arrayListA0z7.add(tlG2);
                    8ek.A02(new 2IP(r84, (1S9) null, (1S9) null, (2JS) null, r33, r82, (5tT) null, (String) null, arrayListA0z7, false), r7, strA0D);
                    i2 = i3;
                }
                mgy3 = null;
                arrayListA0z6.add(new 8er((6C6) null, r38, (5yA) null, (9S6) null, (2Cj) null, r42, (2rI) null, (5pK) null, 9Pv.A06(r13, xte, AbstractC1601L6u.A03(r13, 1, jA07), z7, z8), r7.A01, r47, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num4, (List) null, (Function0) null, l7gA03, (1X4) null, (1X4) null, true, true, true, true, false));
                arrayListA0z.add(new 2IP(r96, (1S9) null, (1S9) null, (2JS) null, r33, r82, (5tT) null, (String) null, arrayListA0z6, false));
            }
            1Rt r12 = Fv8.A0W(r3, j2, j3);
            ArrayList arrayListA0z10 = 001.A0z();
            String strA0I = 2ZT.A0I(r117, 2132029165);
            Integer num5 = 0Rv.A00;
            MGY mgy5 = null;
            if (z4) {
                mgy = MGY.A2j;
                mgy5 = MGY.A1M;
            } else {
                mgy = null;
            }
            C1618L7l c1618L7lA04 = C1618L7l.A04(this, 0);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z10.add(new C3485Ltp(null, null, null, mgy, mgy5, mgy3, null, null, strA0I, num3, num5, num3, numA0w, numA0w, c1618L7lA04, z6, false));
            arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            return new 2IP(r106, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r117.A07();
            throw th;
        }
    }
}
