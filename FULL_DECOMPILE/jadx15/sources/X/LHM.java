package X;

import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.facebook.fds.text.FDSText;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHM extends AbstractC3495Ltz {
    public final MJY A00;
    public final C5044Mfv A01;
    public final MEB A02;
    public final C5087Mgl A03;
    public final String A04;
    public final C1836LHj A05;
    public final MMQ A06;
    public final Function1 A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHM(MJY mjy, C5044Mfv c5044Mfv, MEB meb, C1836LHj c1836LHj, MMQ mmq, C5087Mgl c5087Mgl, String str, Function1 function1) {
        super(4HV.A00(966));
        csz.A0f(str);
        this.A02 = meb;
        this.A01 = c5044Mfv;
        this.A04 = str;
        this.A03 = c5087Mgl;
        this.A06 = mmq;
        this.A07 = function1;
        this.A00 = mjy;
        this.A05 = c1836LHj;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0104  */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r51, MM5 mm5) {
        boolean z;
        boolean zA1Q = 18m.A1Q(r51, mm5);
        4MF r2 = mm5.A00();
        C5044Mfv c5044Mfv = this.A01;
        float fA03 = r2.A03(c5044Mfv.A00);
        float fA04 = r2.A04(c5044Mfv.A01);
        float fA05 = r2.A04(c5044Mfv.A04);
        float fA06 = r2.A04(c5044Mfv.A03);
        float fA07 = r2.A04(c5044Mfv.A05);
        r2.A04(c5044Mfv.A02);
        r2.A04(c5044Mfv.A06);
        MJY mjy = this.A00;
        boolean zA1T = 001.A1T(mjy);
        r51.A09(-1534081099, 0);
        try {
            2Vu r11 = Fv5.A0H(r51, new NMC());
            r51.A09(-1534081098, 0);
            2Vw.A00(r51, new C6524NKy(2, r11, this, zA1T), new Object[]{false, Boolean.valueOf(zA1T)});
            r51.A07();
            int iA00 = AbstractC4469MQu.A00(0Rv.A0j);
            Interpolator interpolator = 7YF.A08.value;
            Interpolator interpolator2 = 1QY.A00;
            2mZ r9 = new 2mZ(interpolator, iA00);
            2mZ r14 = new 2mZ(7YF.A0A.value, 280);
            2mZ r8 = new 2mZ(7YF.A0B.value, 200);
            2mH r15 = 1QY.A04;
            1QY r5 = 1QY.A05(r15, "width-transition");
            61W r4 = 2ae.A08;
            r5.A04(r4);
            ((3DM) r5).A02 = r9;
            1QY r16 = 1QY.A05(r15, "left-addon-transition");
            r16.A04(2ae.A09);
            ((3DM) r16).A02 = r9;
            2mN r3 = 1QY.A08(new String[]{"label-alpha-transition", "menu-icon-alpha-transition"});
            float fA01 = Fv6.A01(r3, 2ae.A00);
            ((3DM) r3).A02 = r14;
            r3.A02(fA01);
            ((3DM) r3).A02 = r8;
            r3.A04(r4);
            r3.A01(fA01);
            ((3DM) r3).A02 = r14;
            r3.A02(fA01);
            ((3DM) r3).A02 = r8;
            1QY r6 = new 1Qa(r3, 0);
            r51.A09(-1534081097, 0);
            boolean zA1V = 001.A1V(2Gp.A00(r51, C6557NMf.A02(r51, 73), new Object[0]));
            if (false != Fv8.A1W(r51, r11)) {
                z = zA1V ? false : true;
            }
            r51.A09(-1534081096, 0);
            if (!z) {
                r5 = null;
            }
            2mc.A00(r51, r5);
            r51.A07();
            r51.A09(-1534081095, 0);
            if (!z) {
                r16 = null;
            }
            2mc.A00(r51, r16);
            r51.A07();
            r51.A09(-1534081094, 0);
            if (!z) {
                r6 = null;
            }
            2mc.A00(r51, r6);
            20X r10 = Fv3.A0R(r51);
            C1836LHj c1836LHj = this.A05;
            1Rt r17 = r10.A00(c1836LHj != null ? c1836LHj.A01 : null);
            1PS r7 = r51.A0D;
            9A6 r12 = 9A6.A00();
            MEB meb = this.A02;
            AbstractC5343Mmn.A0H(r12, meb.backgroundColor, r7);
            4MH r20 = 4MH.A0C;
            AbstractC1601L6u.A1F(r12, r2, r20, r7);
            if (meb.strokeColor != null) {
                r12.setStroke(r7.A0E.A03(r2.A03(5vf.A0O)), Fv5.A01(meb.strokeColor, r7));
            }
            1Rt r18 = 2QL.A03(20Y.A02(r12, r17));
            long jA03 = Fv3.A03(fA03);
            1Rt r26 = 2H1.A0D(2H1.A0C(r18, jA03), jA03);
            long jA04 = Fv3.A03(fA04);
            1Rt r19 = 2H1.A0x(r26, 1S9.A06(jA04), (1S9) null, (1S9) null, 1S9.A06(jA04), (1S9) null, (1S9) null, (1S9) null);
            long jA0O = 2J6.A0O();
            1Rt r39 = 4bK.A01(r7, 20Y.A0P(r19, 1S9.A06(jA0O), 1S9.A06(jA0O)), "width-transition");
            2JR r45 = 2JR.A03;
            2JS r44 = 2JS.A04;
            1Rz r110 = Fv3.A0a();
            r110.A00(mjy != null ? new 2JV(2QL.A0Q(r10, (1S9) null, (Float) null, Float.valueOf(fA01), (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new 2Km(2ZT.A0F(r51, LHQ.A03(mjy.A00.expressiveIconName, c5044Mfv.A09)), ImageView.ScaleType.FIT_CENTER, 4bK.A01(r7, r10, "left-addon-transition"), zA1Q)), false) : null);
            String str = this.A04;
            5Hc r13 = c5044Mfv.A07;
            1js r21 = meb.textColor;
            C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, null, null, null, null, zA1Q ? 1 : 0, 524223, 0L, false, false);
            L78 l78 = (L78) ((AbstractC1610L7d) L78.A00.A0F(null, 4bK.A01(r7, r10, "label-alpha-transition")));
            long jA05 = Fv3.A03(fA05);
            long jA06 = Fv3.A03(fA06);
            long jA07 = Fv3.A03(fA07);
            2JV r38 = new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r44, r45, (5tT) null, (String) null, Fv3.A10(new FDSText(r21, L78.A02(l78, null, null, 1S9.A06(jA05), 1S9.A06(jA07), 1S9.A06(jA06), 1S9.A06(jA07)), r13, null, c2496Ld7, str), r110), false);
            String strA0I = 2ZT.A0I(r51, 2132023736);
            r51.A09(-1534081093, 0);
            return AbstractC4864Mcv.A00(this.A06, new C5208Mjk(meb.overlayType), (C5087Mgl) 2Gp.A00(r51, new C6561NMj(this, r51, strA0I), new Object[]{this.A03, str, false, strA0I, null, c5044Mfv.A08}), new C5621Msr(AbstractC1602L6v.A0F(r2, r20)), new C5022MfV(C5623Mst.A00, 0Rv.A00), r38, r51, "android.widget.Button", QJa.A00, this.A07, false);
        } finally {
            r51.A07();
        }
    }
}
