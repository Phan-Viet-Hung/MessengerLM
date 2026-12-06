package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.animation.Interpolator;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3752LyB extends 1Nm {

    @Comparable(type = 0)
    @Prop(resType = iHq.A09)
    public float A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A06;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Long A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Function1 A09;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0A;

    public C3752LyB() {
        super("FDSProgressRingImpl");
    }

    public static C2569Les A04(1PS r10) {
        C3752LyB c3752LyB = new C3752LyB();
        C2569Les c2569Les = new C2569Les(c3752LyB, r10, 0);
        c2569Les.A03 = new String[]{"enterAnimationDurationMs", "isDeterminate", "outlineColor", "progress", "progressColor", "size", "strokeWidth"};
        BitSet bitSetA0y = Fv3.A0y(7);
        c2569Les.A02 = bitSetA0y;
        c2569Les.A00 = c3752LyB;
        c2569Les.A01 = r10;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2569Les;
    }

    public void A0r(1PS r3, 1Oh r4, Object obj) {
        LAS las = (LAS) obj;
        boolean z = this.A0A;
        Function1 function1 = this.A09;
        csz.A0o(las);
        las.A0F = function1;
        if (!04s.isAnimationDisabled || z) {
            if (las.isRunning()) {
                return;
            }
            las.start();
        } else {
            las.stop();
            las.A03 = -90.0f;
            las.A02 = 270.0f;
            las.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:6:0x003f  */
    public void A0s(1PS r19, 1Oh r20, Object obj) {
        boolean z;
        Number number;
        boolean z2;
        Interpolator interpolator;
        ValueAnimator valueAnimator;
        long jLongValue;
        C3787Lyk c3787Lyk = (C3787Lyk) Fv5.A0J(r19);
        LAS las = (LAS) obj;
        int i = this.A04;
        int i2 = this.A05;
        int i3 = this.A06;
        int i4 = this.A07;
        boolean z3 = this.A0A;
        float f = this.A00;
        int i5 = this.A03;
        Long l = this.A08;
        int i6 = this.A01;
        int i7 = this.A02;
        AtomicReference atomicReference = c3787Lyk.A01;
        AtomicReference atomicReference2 = c3787Lyk.A00;
        csz.A0o(las);
        AbstractC1602L6v.A1O(atomicReference, 14, atomicReference2);
        if (!04s.isAnimationDisabled) {
            z = 7YC.A00(r19.A0B);
        }
        ValueAnimator valueAnimator2 = las.A0C;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = las.A0C;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = las.A0C;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = las.A0D;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        las.unscheduleSelf(las.A0P);
        las.A0E = atomicReference2;
        las.unscheduleSelf(las.A0Q);
        atomicReference2.set(null);
        las.A0K = l != null;
        las.A0H = false;
        las.A0J = false;
        las.A0G = z;
        las.A06 = i5;
        las.A0I = z3;
        las.A03 = -90.0f;
        las.A00 = 0.0f;
        las.A02 = 0.0f;
        las.A07 = -5;
        if (z3) {
            las.A0C = null;
        } else {
            ValueAnimator valueAnimator6 = new ValueAnimator();
            las.A0C = valueAnimator6;
            valueAnimator6.setInterpolator(LAS.A0U);
            ValueAnimator valueAnimator7 = las.A0C;
            if (valueAnimator7 != null) {
                valueAnimator7.setFloatValues(0.0f, 1.0f);
            }
            if (!las.A0K || l == null) {
                ValueAnimator valueAnimator8 = las.A0C;
                if (valueAnimator8 != null) {
                    valueAnimator8.addUpdateListener(las.A0M);
                }
                ValueAnimator valueAnimator9 = las.A0C;
                if (valueAnimator9 != null) {
                    valueAnimator9.setRepeatCount(-1);
                }
                valueAnimator = las.A0C;
                if (valueAnimator != null) {
                    jLongValue = 2000;
                    valueAnimator.setDuration(jLongValue);
                }
            } else {
                jLongValue = l.longValue();
                las.A0B = jLongValue;
                ValueAnimator valueAnimator10 = las.A0C;
                if (valueAnimator10 != null) {
                    valueAnimator10.addUpdateListener(las.A0N);
                }
                ValueAnimator valueAnimator11 = las.A0C;
                if (valueAnimator11 != null) {
                    valueAnimator11.addListener(las.A0L);
                }
                valueAnimator = las.A0C;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(jLongValue);
                }
            }
        }
        Paint paint = las.A0O;
        AbstractC1600L6t.A1J(paint);
        float f2 = i4;
        paint.setStrokeWidth(f2);
        las.A09 = i2;
        las.A08 = i;
        las.A04 = i6;
        las.A05 = i7;
        las.A0A = i3;
        las.A01 = (i3 / 2.0f) - (f2 / 2.0f);
        if (z3 && l == null) {
            number = (Number) atomicReference.getAndSet(Float.valueOf(f));
        } else {
            number = null;
            atomicReference.set(null);
        }
        if (!las.A0I || las.A0K) {
            las.A00(f);
            return;
        }
        ValueAnimator valueAnimator12 = las.A0D;
        if (valueAnimator12 != null) {
            valueAnimator12.cancel();
        }
        float fA02 = number != null ? 1Zw.A02(number.floatValue()) : 0.0f;
        if (Math.abs(fA02 - f) > 9.999999747378752E-5d) {
            int i8 = (int) (f * 100.0f);
            if (i8 == 0) {
                las.A07 = -5;
            }
            int i9 = (i8 / 5) * 5;
            if (i9 > las.A07) {
                las.A07 = i9;
                Function1 function1 = las.A0F;
                if (function1 != null) {
                    Fv3.A1Z(function1, i9);
                }
            }
            if (number != null) {
                z2 = Math.abs((double) number.floatValue()) <= 9.999999747378752E-5d;
            }
            long jA00 = (long) (ANR.A00(f, fA02) * 100.0f * 16.0f);
            if (!z2 || f <= 0.0f) {
                interpolator = LAS.A0U;
            } else {
                interpolator = 7YF.A02.value;
                int i10 = las.A06;
                if (i10 > 0) {
                    jA00 = i10;
                }
            }
            if (!las.A0G && jA00 > 0) {
                las.A00 = fA02;
                las.A02 = 360.0f * fA02;
                las.invalidateSelf();
                ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], fA02, f, 1);
                valueAnimatorA09.setInterpolator(interpolator);
                valueAnimatorA09.setDuration(jA00);
                L7F.A01(valueAnimatorA09, las, 5);
                0Hq.A00(valueAnimatorA09);
                las.A0D = valueAnimatorA09;
                return;
            }
        }
        las.A00 = f;
        las.A02 = f * 360.0f;
        las.invalidateSelf();
    }

    public void A0t(1PS r2, 1Oh r3, Object obj) {
        LAS las = (LAS) obj;
        csz.A0o(las);
        las.A0F = null;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3787Lyk();
    }

    public void A14(1PS r4, 2vS r5) {
        C3787Lyk c3787Lyk = (C3787Lyk) r5;
        AtomicReference atomicReference = new AtomicReference(null);
        AtomicReference atomicReference2 = new AtomicReference(null);
        c3787Lyk.A01 = atomicReference;
        c3787Lyk.A00 = atomicReference2;
    }

    public boolean A15() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A01;
    }

    public boolean implementsShouldUpdate() {
        return true;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3752LyB c3752LyB = (C3752LyB) r5;
                if (this.A01 == c3752LyB.A01 && this.A02 == c3752LyB.A02 && this.A03 == c3752LyB.A03 && this.A0A == c3752LyB.A0A) {
                    Function1 function1 = this.A09;
                    Function1 function2 = c3752LyB.A09;
                    if (function1 != null) {
                        if (function1.equals(function2)) {
                        }
                    } else if (function2 != null) {
                        return false;
                    }
                    Long l = this.A08;
                    Long l2 = c3752LyB.A08;
                    if (l != null) {
                        if (!l.equals(l2)) {
                            return false;
                        }
                    } else if (l2 != null) {
                        return false;
                    }
                    if (this.A04 != c3752LyB.A04 || Float.compare(this.A00, c3752LyB.A00) != 0 || this.A05 != c3752LyB.A05 || this.A06 != c3752LyB.A06 || this.A07 != c3752LyB.A07) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean isPureRender() {
        return true;
    }

    public Object onCreateMountContent(Context context) {
        return new LAS();
    }

    public boolean shouldUpdate(1Jx r25, 2vS r26, 1Jx r27, 2vS r28) {
        C3752LyB c3752LyB = (C3752LyB) r25;
        C3752LyB c3752LyB2 = (C3752LyB) r27;
        return (csz.areEqual(c3752LyB == null ? null : Integer.valueOf(c3752LyB.A04), c3752LyB2 == null ? null : Integer.valueOf(c3752LyB2.A04)) && csz.areEqual(c3752LyB == null ? null : Integer.valueOf(c3752LyB.A05), c3752LyB2 == null ? null : Integer.valueOf(c3752LyB2.A05)) && csz.areEqual(c3752LyB == null ? null : Integer.valueOf(c3752LyB.A06), c3752LyB2 == null ? null : Integer.valueOf(c3752LyB2.A06)) && csz.areEqual(c3752LyB == null ? null : Integer.valueOf(c3752LyB.A07), c3752LyB2 == null ? null : Integer.valueOf(c3752LyB2.A07)) && csz.areEqual(c3752LyB == null ? null : Boolean.valueOf(c3752LyB.A0A), c3752LyB2 == null ? null : Boolean.valueOf(c3752LyB2.A0A)) && csz.A18(c3752LyB == null ? null : Float.valueOf(c3752LyB.A00), c3752LyB2 == null ? null : Float.valueOf(c3752LyB2.A00)) && csz.areEqual(c3752LyB == null ? null : Integer.valueOf(c3752LyB.A03), c3752LyB2 == null ? null : Integer.valueOf(c3752LyB2.A03)) && csz.areEqual(c3752LyB == null ? null : c3752LyB.A08, c3752LyB2 == null ? null : c3752LyB2.A08) && csz.areEqual(c3752LyB != null ? 001.A0L() : null, c3752LyB2 != null ? 001.A0L() : null) && csz.areEqual(c3752LyB == null ? null : Integer.valueOf(c3752LyB.A01), c3752LyB2 == null ? null : Integer.valueOf(c3752LyB2.A01)) && csz.areEqual(c3752LyB == null ? null : Integer.valueOf(c3752LyB.A02), c3752LyB2 != null ? Integer.valueOf(c3752LyB2.A02) : null)) ? false : true;
    }
}
