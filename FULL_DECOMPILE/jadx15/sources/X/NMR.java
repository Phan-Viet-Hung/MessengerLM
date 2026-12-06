package X;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMR extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMR(4MF r2, C3622Lw3 c3622Lw3, 2Gk r4, 9A6 r5, List list, float f, int i) {
        super(0);
        this.$t = i;
        if (i != 0) {
            this.A01 = r5;
            this.A05 = c3622Lw3;
            this.A00 = f;
            this.A03 = r2;
            this.A04 = r4;
        } else {
            this.A05 = c3622Lw3;
            this.A03 = r2;
            this.A01 = r5;
            this.A04 = r4;
            this.A00 = f;
        }
        this.A02 = list;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0062  */
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                4MF r5 = (4MF) this.A03;
                long jA0G = AbstractC1602L6v.A0G(r5, 69D.A0e);
                20X r1 = 1Rt.A02;
                1Rt r9 = 20Y.A02((Drawable) this.A01, r1);
                ArrayList arrayListA0z = 001.A0z();
                Fv7.A1N((2Gk) this.A04, 2H1.A0F(Fv6.A0J(r1, this.A00), AbstractC1603L6w.A0W(r5, 69D.A1E)), arrayListA0z, new Him(jA0G, this.A02, 0));
                return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case TonePalette.NEUTRAL /* 1 */:
                20X r2 = 1Rt.A02;
                1Rt r48 = 20Y.A02((Drawable) this.A01, r2);
                ArrayList arrayListA0z2 = 001.A0z();
                1Rt r3 = Fv6.A0J(r2, this.A00);
                4MF r4 = (4MF) this.A03;
                1Rt r17 = 2H1.A0F(r3, AbstractC1603L6w.A0W(r4, 69D.A1E));
                69D r6 = 69D.A0e;
                long jA0G2 = AbstractC1602L6v.A0G(r4, r6);
                long jA0G3 = AbstractC1602L6v.A0G(r4, 69D.A1D);
                long jA0G4 = AbstractC1602L6v.A0G(r4, r6);
                2Gk r7 = (2Gk) this.A04;
                8ej r13 = 8ei.A00(r7, (1S9) null, 1S9.A06(jA0G3), 1S9.A06(jA0G2), 1S9.A06(jA0G4));
                long jA07 = ANS.A07();
                1PS r8 = r7.A0D;
                04s r10 = r8.A03.A01;
                XTE xte = r10.A06;
                boolean z = r10.A0O;
                boolean z2 = r10.A0g;
                Integer num = 0Rv.A00;
                8ek r11 = Fv3.A0b(r8);
                Iterable iterable = (Iterable) this.A02;
                8ek.A05(r11, iterable, C6610NOh.A03(iterable, 116), NPN.A00);
                arrayListA0z2.add(new 8er((6C6) null, r13, (5yA) null, (9S6) null, (2Cj) null, r17, (2rI) null, (5pK) null, 9Pv.A06(r8, xte, Fv3.A02(r8, jA07), z, z2), r11.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                return new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                IzO izO = (IzO) this.A05;
                2Gk r0 = (2Gk) this.A04;
                float f = this.A00;
                Cp2 cp2 = (Cp2) this.A01;
                Vks vks = (Vks) this.A02;
                DUj dUj = (DUj) this.A03;
                1PS r12 = r0.A0D;
                8f2 r14 = 8f0.A05(r12);
                r14.A28(IzO.A05);
                JSJ jsj = izO.A03;
                r14.A24(09E.A04(jsj.A04));
                r14.A25(vks != null ? new 8ue(vks) : null);
                r14.A0T(100.0f);
                r14.A0g(100.0f);
                2Qr r15 = new 2Qr(2Qp.A0i);
                r15.A08(2Qt.A01);
                r15.A0R = new AVN(cp2, dUj, f, 0);
                if (18n.A1U(jsj.A02)) {
                    float fA09 = 4MF.A01(r12).A09(4MH.A0p, r12);
                    r15.A0M = 8f6.A01(fA09, fA09, 0.0f, 0.0f);
                }
                ANS.A1A(r14, r15);
                return Fv5.A0C(r14);
            default:
                2np r16 = (2np) this.A03;
                boolean zA1a = Fv7.A1a(r16);
                C3601Lvi c3601Lvi = (C3601Lvi) this.A05;
                1Rt r18 = C3601Lvi.A0C;
                boolean z3 = c3601Lvi.A02;
                AbstractC1601L6u.A1Q(r16, z3);
                if (zA1a) {
                    if (z3) {
                        Dhj.A14((2np) this.A04);
                        ((LAM) this.A02).A01(0.0f);
                        Fv4.A1G((1PX) this.A01, this.A00);
                    } else {
                        2np r19 = (2np) this.A04;
                        Dhj.A14(r19);
                        LAM lam = (LAM) this.A02;
                        ValueAnimator valueAnimatorA0J = AbstractC1602L6v.A0J(AbstractC1600L6t.A1b(lam.A02, 2), 1.0f);
                        Object obj = this.A01;
                        float f2 = this.A00;
                        valueAnimatorA0J.setDuration(250L);
                        valueAnimatorA0J.addUpdateListener(new RsX(obj, lam, f2, 3));
                        0Hq.A00(valueAnimatorA0J);
                        r19.A03(valueAnimatorA0J);
                    }
                } else if (z3) {
                    Dhj.A14((2np) this.A04);
                    ((LAM) this.A02).A01(0.0f);
                    Fv4.A1G((1PX) this.A01, this.A00);
                }
                return Fv3.A0K(new Hie(34, this.A02, this.A04, this.A01, c3601Lvi));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMR(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, float f, int i) {
        super(0);
        this.$t = i;
        this.A05 = obj4;
        this.A04 = obj2;
        this.A00 = f;
        this.A01 = obj3;
        this.A02 = obj;
        this.A03 = obj5;
    }
}
