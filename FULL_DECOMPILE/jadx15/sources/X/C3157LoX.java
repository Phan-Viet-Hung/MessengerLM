package X;

import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3157LoX extends 1NX {
    public 1Rt A00;
    public MLG A01;
    public CharSequence A02;
    public String A03;
    public Function0 A04;
    public Function1 A05;
    public Function1 A06;
    public fum A07;
    public fum A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public 1Jx render(2Gk r38) {
        2JV r18;
        csz.A0q(r38, 0);
        r38.A09(-1116429686, 0);
        try {
            2mH r8 = 1QY.A04;
            2mN r6 = 1QY.A05(r8, "overlay-appear-transition-key");
            61W r2 = 2ae.A00;
            float fA01 = Fv6.A01(r6, r2);
            r6.A02(fA01);
            Fv3.A1F(new LinearInterpolator(), r6, 200);
            2mc.A00(r38, r6);
            r38.A07();
            r38.A09(-1116429685, 0);
            2mN r3 = AbstractC1603L6w.A0P(r8, r2, "scrim-disappear-transition-key");
            r3.A01(fA01);
            r3.A02(fA01);
            Fv3.A1F(new LinearInterpolator(), r3, 200);
            2mc.A00(r38, r3);
            r38.A07();
            r38.A09(-1116429684, 0);
            2Vu r7 = C6567NMp.A03(r38, 166);
            MLG mlg = this.A01;
            String str = mlg.A02;
            Fqo fqoA04 = str != null ? 8f3.A04(str, (java.util.Map) null) : null;
            long jA07 = AbstractC5346Mmq.A07(r38, MGT.A0I);
            if (this.A09) {
                r18 = new 2JV(20Y.A05(new G2i(this.A0C ? r38.Fzs(jA07) : 0), 20Y.A0d(4bK.A01(r38.A0D, 20Y.A0H(2QR.A00(AbstractC1603L6w.A0F(1Rt.A02), 4HX.A1X(r7) ? 0 : 4), AbstractC5346Mmq.A06(r38, MGY.A2s, null)), "scrim-disappear-transition-key"), true)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            } else {
                1Jx r9 = mlg.A01;
                if (r9 != null) {
                    r18 = new 2JV(4bK.A01(r38.A0D, AbstractC1603L6w.A0F(1Rt.A02), "overlay-appear-transition-key"), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r9), false);
                } else {
                    r18 = null;
                }
            }
            ewE ewe = new ewE(C6615NOm.A04(r7, this, 61));
            r38.A09(-1116429683, 0);
            C5110MhA c5110MhA = (C5110MhA) C6556NMe.A00(r38, this, new Object[]{mlg}, 81);
            r38.A07();
            long jA0G = 2J6.A0G();
            r38.A09(-1116429682, 0);
            String str2 = this.A03;
            int iA03 = Fv8.A03(r38, new C6515NKp(r38, jA0G, 4), new Object[]{str2});
            r38.A09(-1116429681, 0);
            2Vw.A00(r38, new C1649L8q(iA03, 4, jA0G, r38, c5110MhA, this, r7), new Object[]{str2, r7.getValue()});
            r38.A07();
            1Pz r4 = c5110MhA.A00;
            C3579LvM c3579LvM = new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, r18, 20Y.A0R(1Rt.A02, c5110MhA.A01).A00(this.A00), fqoA04 != null ? C6206N6k.A00 : C6205N6j.A00, null, ewe, this.A02, this.A0B ? 400 : null, C6556NMe.A02(this, 79), C6570NMs.A00(c5110MhA, this, 26), C6556NMe.A02(this, 80), C6613NOk.A04(this, 15), this.A0A ? 150 : 0, jA07, this.A0C, false, false);
            ((1Jx) c3579LvM).mHandle = r4;
            return c3579LvM;
        } catch (Throwable th) {
            r38.A07();
            throw th;
        }
    }
}
