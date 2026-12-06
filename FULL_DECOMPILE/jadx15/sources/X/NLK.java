package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLK extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLK(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(0);
        this.$t = i;
        this.A04 = z;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0191  */
    public /* bridge */ /* synthetic */ Object invoke() {
        2Vu r1;
        int i;
        boolean zA1X;
        boolean zA1Z;
        boolean zA1Z2;
        boolean zA1Z3;
        boolean z;
        ValueAnimator valueAnimatorOfFloat;
        Function0 function0A02;
        fum fumVar;
        switch (this.$t) {
            case 0:
                2np r7 = (2np) this.A00;
                Dhj.A14(r7);
                Gb3 gb3 = (Gb3) this.A03;
                5lx r0 = Gb3.A0F;
                int i2 = gb3.A00;
                if (i2 > 0) {
                    boolean z2 = this.A04;
                    2Vu r6 = (2Vu) this.A02;
                    if (z2) {
                        C6614NOl.A04(r6, gb3, 34);
                        r1 = (2Vu) this.A01;
                        i = 35;
                    } else {
                        C6608NOf.A02(r6, 61);
                        int iMin = Math.min(24, i2);
                        ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(0, iMin);
                        Object obj = this.A01;
                        valueAnimatorA08.setDuration(1000L);
                        AbstractC1601L6u.A1C(valueAnimatorA08);
                        valueAnimatorA08.addUpdateListener(new RsO(iMin, 0, r6, gb3));
                        valueAnimatorA08.addListener(new C1678L9u(obj, gb3, 0));
                        0Hq.A00(valueAnimatorA08);
                        r7.A03(valueAnimatorA08);
                    }
                    return C1629L7w.A00(r7, 48);
                }
                C6608NOf.A02((2Vu) this.A02, 60);
                r1 = (2Vu) this.A01;
                i = 33;
                C6614NOl.A04(r1, gb3, i);
                return C1629L7w.A00(r7, 48);
            case TonePalette.NEUTRAL /* 1 */:
                if (!this.A04) {
                    return null;
                }
                Number number = (Number) this.A00;
                1PS r2 = ((2Gk) this.A03).A0D;
                return number != null ? new C5228Mk7(r2.A0B, (C4681MZi) this.A02, (Function1) this.A01, number.longValue()) : new C5228Mk7(r2.A0B, (C4681MZi) this.A02, (Function1) this.A01);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4681MZi c4681MZi = (C4681MZi) this.A02;
                if (c4681MZi == null || !this.A04) {
                    return null;
                }
                Number number2 = (Number) this.A01;
                Context context = ((2Gk) this.A03).A0D.A0B;
                if (number2 != null) {
                    return new C5306Mm3(context, c4681MZi, Long.valueOf(number2.longValue()), (Function0) this.A00, 18m.A1U(context, c4681MZi));
                }
                return new C5306Mm3(context, c4681MZi, (Function0) this.A00);
            case 3:
                if (!this.A04) {
                    C3583LvQ c3583LvQ = (C3583LvQ) this.A03;
                    boolean zA1X2 = 18n.A1X(c3583LvQ.A0a);
                    zA1X = c3583LvQ.A0d;
                    zA1Z = AbstractC1602L6v.A1Z(this.A01);
                    zA1Z2 = AbstractC1602L6v.A1Z(this.A02);
                    zA1Z3 = AbstractC1602L6v.A1Z(this.A00);
                    if (zA1X2) {
                        if (zA1X && !zA1Z && !zA1Z2) {
                            z = true;
                            if (zA1Z3) {
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 4:
                if (this.A04) {
                    z = false;
                } else {
                    zA1X = 18n.A1X(((C3583LvQ) this.A03).A0a);
                    zA1Z = AbstractC1602L6v.A1Z(this.A01);
                    zA1Z2 = AbstractC1602L6v.A1Z(this.A02);
                    zA1Z3 = AbstractC1602L6v.A1Z(this.A00);
                    if (zA1X) {
                        z = false;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 5:
                if (this.A04) {
                    2np r9 = (2np) this.A00;
                    Dhj.A14(r9);
                    2Gk r10 = (2Gk) this.A01;
                    Object obj2 = this.A02;
                    int i3 = ((C3607Lvo) this.A03).A01;
                    boolean zA1Q = 18m.A1Q(r10, obj2);
                    double d = i3;
                    long jSin = ((long) (Math.sin(1.3d * d) * 500.0d)) + 3000;
                    ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], 0.0f, -((float) Math.rint(AbstractC1602L6v.A03(r10, ((float) (Math.cos(d * 0.7d) * 0.800000011920929d)) + 2.5f))), zA1Q ? 1 : 0);
                    valueAnimatorA09.setDuration(jSin);
                    valueAnimatorA09.setStartDelay((long) (350.0d * d));
                    valueAnimatorA09.setInterpolator(new AccelerateDecelerateInterpolator());
                    valueAnimatorA09.setRepeatMode(2);
                    valueAnimatorA09.setRepeatCount(-1);
                    L7F.A01(valueAnimatorA09, obj2, 30);
                    0Hq.A00(valueAnimatorA09);
                    r9.A03(valueAnimatorA09);
                }
                return C6559NMh.A00(this.A00, 59);
            case 6:
                if (this.A04) {
                    2np r8 = (2np) this.A01;
                    Dhj.A14(r8);
                    float[] fArr = {0.01f, 1.0f};
                    if (AbstractC1602L6v.A1Z(this.A00)) {
                        // fill-array-data instruction
                        fArr[0] = 1.0f;
                        fArr[1] = 0.01f;
                        valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                        Object obj3 = this.A02;
                        Object obj4 = this.A03;
                        valueAnimatorOfFloat.setDuration(100L);
                        L7F.A01(valueAnimatorOfFloat, obj3, 31);
                        C1677L9t.A00(valueAnimatorOfFloat, obj4, 9);
                    } else {
                        valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                        Object obj5 = this.A02;
                        valueAnimatorOfFloat.setDuration(100L);
                        L7F.A01(valueAnimatorOfFloat, obj5, 32);
                    }
                    0Hq.A00(valueAnimatorOfFloat);
                    r8.A03(valueAnimatorOfFloat);
                    function0A02 = C6559NMh.A02(r8, 60);
                } else {
                    function0A02 = L7B.A06(33);
                }
                return Fv3.A0K(function0A02);
            case 7:
                2Vu r3 = (2Vu) this.A01;
                Object obj6 = this.A00;
                r3.A04(C6611NOi.A03(obj6, 106));
                NOI.A00((2Vu) this.A02, 12, this.A04);
                if (obj6 != null && (fumVar = ((C3192Lp6) this.A03).A0I) != null) {
                    fumVar.invoke(obj6, (Object) null);
                }
                return L7B.A00(90);
            default:
                if (this.A04) {
                    Fv4.A1G((1PX) this.A02, 1.0f);
                    Fv4.A1G((1PX) this.A00, 0.0f);
                }
                ((2Vu) this.A01).A03(001.A0M());
                Function0 function0 = ((C3474Lte) this.A03).A0A;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
        }
    }
}
