package X;

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.view.View;
import com.facebook.litho.ComponentTree;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lv8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3565Lv8 extends 1NX {
    public long A00;
    public Rr9 A01;
    public hVi A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static final 2IP A03(65P r22, C3565Lv8 c3565Lv8) {
        2JS r10 = 2JS.A04;
        2JR r11 = 2JR.A03;
        20X r4 = 1Rt.A02;
        long j = c3565Lv8.A00;
        1Rt r6 = 20Y.A0c(2QL.A0R(Fv4.A0S(r4, j), r10), false);
        ArrayList arrayListA0z = 001.A0z();
        Path pathA00 = Rln.A00(r22.Fzs(j));
        1Rt r21 = Fv4.A0S(r4, j);
        MigColorScheme migColorScheme = c3565Lv8.A03;
        Integer numValueOf = Integer.valueOf(r22.Fzs(j));
        hVi hvi = c3565Lv8.A02;
        if (hvi == null || !hvi.A0v) {
            numValueOf = null;
        }
        arrayListA0z.add(new Qr9(pathA00, AbstractC5319MmO.A02(r22, migColorScheme, numValueOf, 2132035961), (ComponentTree) null, (3bF) null, r21, (RWr) null, false));
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final void A04(View view, 2Gk r20, 1PX r21, 1PX r22, 1PX r23, 1PX r24, 1PX r25, 1PX r26, 1PX r27, 2np r28, 2Vu r29, C3565Lv8 c3565Lv8, float f, float f2, boolean z) {
        if (Fv3.A0u(r28) == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            r28.A03(valueAnimatorOfFloat);
            if (z) {
                ((RqB) 195.A02(100231)).A04();
            }
            c3565Lv8.A05.invoke();
            hVi hvi = c3565Lv8.A02;
            boolean zA1K = hvi != null ? 18m.A1K(hvi.A0v ? 1 : 0, false) : false;
            boolean z2 = !zA1K;
            if (zA1K) {
                Fv4.A1G(r21, 0.0f);
            }
            csz.A0p(valueAnimatorOfFloat);
            valueAnimatorOfFloat.addListener(new C5348Mms(c3565Lv8, r29, 2));
            Rr9 rr9 = c3565Lv8.A01;
            if (rr9 == null) {
                valueAnimatorOfFloat.setDuration(250L);
                AbstractC1601L6u.A1B(valueAnimatorOfFloat);
                valueAnimatorOfFloat.addUpdateListener(new C5357Mn1(r23, r24, r25, r26, r27, r22, r21, c3565Lv8, f2 * 1.2f, (-f) * 1.2f, 0.0f + 15.0f, z2));
                0Hq.A00(valueAnimatorOfFloat);
                return;
            }
            Rmm rmm = Rmm.A05;
            boolean z3 = !rr9.A0V;
            rr9.A0V = z3;
            RBu rBuA01 = rmm.A01(view, f, 0.0f, z3);
            valueAnimatorOfFloat.addUpdateListener(new RsW(r23, r24, rBuA01));
            Rmm.A00(valueAnimatorOfFloat, r20.A0D.A0B, r22, rBuA01, rr9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x026d  */
    /* JADX WARN: Code duplicated, block: B:58:0x027f  */
    public 1Jx render(2Gk r45) {
        2np r22;
        1Rt r1;
        1Rt r7;
        2JV r2;
        csz.A0q(r45, 0);
        r45.A09(-1730218728, 0);
        try {
            2Vu r26 = AbstractC1602L6v.A0X(r45, L75.A04(107));
            r45.A09(-1730218727, 0);
            2np r16 = L75.A00(r45, 106);
            r45.A09(-1730218726, 0);
            2np r15 = L75.A00(r45, 105);
            r45.A09(-1730218725, 0);
            Unit unit = Unit.INSTANCE;
            2Vw.A00(r45, C1617L7k.A04(r15, 55), new Object[]{unit});
            r45.A07();
            Rr9 rr9 = this.A01;
            if (rr9 != null) {
                r45.A09(-1730218724, 0);
                r22 = L75.A00(r45, 109);
            } else {
                r22 = null;
            }
            long j = this.A00;
            float fA00 = Fv3.A00(r45, j);
            float f = Fv5.A0A(r45.A0D).widthPixels;
            r45.A09(-1730218723, 0);
            1PX r13 = (1PX) L75.A02(r45, new Object[0], 103);
            r45.A07();
            r45.A09(-1730218722, 0);
            1PX r12 = (1PX) L75.A02(r45, new Object[0], 104);
            r45.A07();
            r45.A09(-1730218721, 0);
            1PX r11 = (1PX) C1617L7k.A01(r45, this, new Object[0], 56);
            r45.A07();
            r45.A09(-1730218720, 0);
            1PX r10 = (1PX) L75.A02(r45, new Object[0], 101);
            r45.A07();
            r45.A09(-1730218719, 0);
            1PX r9 = (1PX) L75.A02(r45, new Object[0], 102);
            r45.A07();
            r45.A09(-2097172937, 0);
            1PX r3 = (1PX) L75.A02(r45, new Object[0], 100);
            r45.A07();
            r45.A09(-2097172936, 0);
            1PX r20 = (1PX) L75.A02(r45, new Object[0], 108);
            r45.A07();
            r45.A09(-2097172935, 0);
            C2599LfW c2599LfW = (C2599LfW) C1617L7k.A01(r45, this, new Object[]{rr9}, 59);
            r45.A07();
            r45.A09(-2097172934, 0);
            1S9 r0 = 1S9.A06(j);
            MigColorScheme migColorScheme = this.A03;
            hVi hvi = this.A02;
            2IP r18 = Fv9.A0L(r45, C6569NMr.A03(r45, this, 165), new Object[]{r0, migColorScheme, hvi});
            r45.A09(-2097172933, 0);
            2Vw.A00(r45, new C6549NLx(r45, r20, r3, r13, r12, r11, r10, r9, r22, r15, r26, this, fA00, f), new Object[]{Boolean.valueOf(this.A08)});
            if (Fv8.A1W(r45, r26)) {
                return null;
            }
            20X r8 = 1Rt.A02;
            1Rt r17 = 2QR.A04(20Y.A0c(r8, false), C6616NOn.A02(r16, this, 96)).A00(AbstractC5319MmO.A01(rr9, C1617L7k.A04(r15, 57), new NO2(r45, r20, r3, r13, r12, r11, r10, r9, r15, r26, this, fA00, f), this.A09));
            if (r22 != null) {
                r1 = 3FT.A01(r8, new C5915Mxc(r22), new Object[]{unit});
            } else {
                r1 = null;
            }
            1Rt r14 = r17.A00(r1);
            1Rt r25 = 5H5.A00(r3, 5H5.A04(r9, 5H5.A03(r10, 5H5.A02(r11, 5H5.A06(r12, 5H5.A05(r13, 20Y.A0c(Fv5.A0W(r8, j), false)))))));
            ArrayList arrayListA0z = 001.A0z();
            if (r18 == null) {
                r18 = A03(r45, this);
            }
            arrayListA0z.add(r18);
            2IP r4 = new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            1Rt r19 = 2QL.A0J(2QL.A06(AbstractC1601L6u.A0S(r20, Fv3.A0W(r8, (int) f))), Fv4.A0d((int) AbstractC1600L6t.A00(fA00, f)), 1S9.A06(j));
            if (hvi == null) {
                r7 = AbstractC1601L6u.A0S(r20, 2H1.A09(r8, 2ZT.A02(r45)));
                if (this.A0A) {
                    r7 = 2QL.A0C(2QL.A06(r7), 1S9.A06(j));
                }
                r2 = AbstractC5319MmO.A05(r45, r7, migColorScheme, 2J6.A0H());
            } else if (hvi.A0x) {
                r2 = AbstractC5319MmO.A04(r45, r19, hvi, migColorScheme, this.A07);
            } else if (hvi.A0v) {
                r2 = AbstractC5319MmO.A05(r45, r19, migColorScheme, ((long) hvi.A02) | 9221401712017801216L);
            } else {
                r7 = AbstractC1601L6u.A0S(r20, 2H1.A09(r8, 2ZT.A02(r45)));
                if (this.A0A) {
                    r7 = 2QL.A0C(2QL.A06(r7), 1S9.A06(j));
                }
                r2 = AbstractC5319MmO.A05(r45, r7, migColorScheme, 2J6.A0H());
            }
            if (this.A0A) {
                return new 2IM(Fv4.A0S(r14, j), (2JS) null, (2JR) null, L8U.A00(r4, r2, this, c2599LfW, 26));
            }
            2JS r21 = 2JS.A04;
            2JR r110 = 2JR.A03;
            1Rt r5 = 2QL.A06(Fv7.A0W(r14));
            ArrayList arrayListA0w = 18l.A0w(r4);
            arrayListA0w.add(r2);
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r21, r110, (5tT) null, (String) null, arrayListA0w, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
