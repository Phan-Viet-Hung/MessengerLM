package X;

import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Loc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3162Loc extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public String A06;
    public String A07;
    public String A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;

    public 1Jx render(2Gk r24) {
        int i;
        1S9 r9;
        Tmc tmc;
        csz.A0q(r24, 0);
        r24.A09(1392366172, 0);
        try {
            AtomicBoolean atomicBoolean = (AtomicBoolean) L75.A02(r24, new Object[0], 36);
            r24.A07();
            r24.A09(1392366173, 0);
            AtomicBoolean atomicBoolean2 = (AtomicBoolean) L75.A02(r24, new Object[0], 37);
            r24.A07();
            r24.A09(1392366174, 0);
            1Pz r1 = (1Pz) L75.A02(r24, new Object[0], 33);
            r24.A07();
            r24.A09(1392366175, 0);
            2Vu r12 = L75.A01(r24, 34);
            r24.A09(1392366176, 0);
            5zU r10 = 7HU.A00(r24, 1Eu.A00);
            r24.A07();
            r24.A09(1392366177, 0);
            2np r13 = L75.A00(r24, 32);
            r24.A09(1392366178, 0);
            2np r11 = L75.A00(r24, 35);
            r24.A09(1392366179, 0);
            2Vw.A00(r24, new NMU(3, r10, r11, r24, r12, r13, this), new Object[]{Unit.INSTANCE});
            if (Fv8.A1W(r24, r12)) {
                TeR teRA04 = Tmc.A04(r24.A0D);
                teRA04.A1V(r1);
                teRA04.A23(this.A02);
                teRA04.A0f(32.0f);
                i = this.A01;
                teRA04.A0S(i);
                float f = this.A00;
                teRA04.A0p(f - 8.0f);
                teRA04.A0q(f);
                teRA04.A0R(0.0f);
                r9 = null;
                teRA04.A1I(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 124)));
                teRA04.A1m(this.A06);
                teRA04.A24(new C2348LaX(2));
                teRA04.A1T(new 2LP((1PS) null, (Function0) null, new NNX(10, r1, r24, atomicBoolean2, this, r11, atomicBoolean)));
                teRA04.A1q(this.A07);
                teRA04.A1o("android.widget.Button");
                teRA04.A0B();
                tmc = teRA04.A00;
                csz.A0p(tmc);
            } else {
                2KG r7 = 2KB.A04(r24.A0D);
                r7.A25(this.A03);
                r7.A23(this.A04);
                r7.A27(ImageView.ScaleType.CENTER_INSIDE);
                r7.A0f(32.0f);
                i = this.A01;
                r7.A0S(i);
                r7.A0p(4.0f);
                r7.A0q(12.0f);
                r7.A0R(0.0f);
                r9 = null;
                r7.A1I(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 125)));
                r7.A1m(this.A06);
                r7.A1T(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(atomicBoolean2, this, 71)));
                r7.A1q(this.A07);
                r7.A1o("android.widget.Button");
                r7.A0B();
                tmc = r7.A00;
                csz.A0p(tmc);
            }
            Function0 function0 = this.A0B;
            1Rt r6 = 1Rt.A02;
            if (function0 != null) {
                r6 = 20Y.A0W(r6, C6614NOl.A03(this, 126));
            }
            return new 2JV(2QL.A0Q(Fv7.A0X(r6, i), r9, r9, Float.valueOf(0.0f), r9).A00(r6), r9, r9, r9, r9, 2JS.A04, 2JR.A03, r9, r9, 18l.A0w(tmc), false);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
