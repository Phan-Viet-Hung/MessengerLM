package X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCA implements Runnable {
    public static final String __redex_internal_original_name = "StatusAuraAnimationComponent$render$1$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C4662MYk A02;
    public final /* synthetic */ C2864Ljo A03;
    public final /* synthetic */ LAI A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ AnimatorSet[] A06;
    public final /* synthetic */ ValueAnimator[] A07;

    public NCA(C4662MYk c4662MYk, C2864Ljo c2864Ljo, LAI lai, List list, AnimatorSet[] animatorSetArr, ValueAnimator[] valueAnimatorArr, float f, int i) {
        this.A02 = c4662MYk;
        this.A01 = i;
        this.A05 = list;
        this.A07 = valueAnimatorArr;
        this.A03 = c2864Ljo;
        this.A06 = animatorSetArr;
        this.A04 = lai;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        int i;
        C4662MYk c4662MYk = this.A02;
        if (c4662MYk.A00 == this.A01) {
            Integer[] numArr = c4662MYk.A05;
            List list = this.A05;
            Set setA1Z = QJb.A1Z(list);
            for (int i2 = 0; i2 < 3; i2++) {
                Integer num = numArr[i2];
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (!setA1Z.contains(num)) {
                        ValueAnimator[] valueAnimatorArr = this.A07;
                        ValueAnimator valueAnimator = valueAnimatorArr[i2];
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (this.A03.A03) {
                            AnimatorSet[] animatorSetArr = this.A06;
                            AnimatorSet animatorSet = animatorSetArr[i2];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            animatorSetArr[i2] = null;
                            LAI lai = this.A04;
                            if (i2 >= 0) {
                                lai.A00[i2] = null;
                            }
                            lai.invalidateSelf();
                            numArr[i2] = null;
                        } else {
                            LAI lai2 = this.A04;
                            SXy sXy = new SXy(lai2, i2, iIntValue, 4);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            Fv7.A15(valueAnimatorOfFloat, 600L);
                            L7F.A01(valueAnimatorOfFloat, sXy, 34);
                            valueAnimatorArr[i2] = valueAnimatorOfFloat;
                            ValueAnimator valueAnimator2 = valueAnimatorArr[i2];
                            if (valueAnimator2 != null) {
                                valueAnimator2.addListener(new C1672L9o(lai2, this.A06, i2));
                            }
                            ValueAnimator valueAnimator3 = valueAnimatorArr[i2];
                            if (valueAnimator3 != null) {
                                0Hq.A00(valueAnimator3);
                            }
                            numArr[i2] = null;
                        }
                    }
                }
            }
            Set setA1Z2 = QJb.A1Z(18r.A0L(numArr));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iA03 = 18m.A03(it);
                Integer numValueOf = Integer.valueOf(iA03);
                if (!setA1Z2.contains(numValueOf)) {
                    1LE r2 = new 1LE(0, 2, 1);
                    do {
                        if (!r2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = r2.next();
                    } while (numArr[001.A00(next)] != null);
                    Number number = (Number) next;
                    if (number != null) {
                        int iIntValue2 = number.intValue();
                        numArr[iIntValue2] = numValueOf;
                        ValueAnimator[] valueAnimatorArr2 = this.A07;
                        ValueAnimator valueAnimator4 = valueAnimatorArr2[iIntValue2];
                        if (valueAnimator4 != null) {
                            valueAnimator4.cancel();
                        }
                        AnimatorSet[] animatorSetArr2 = this.A06;
                        AnimatorSet animatorSet2 = animatorSetArr2[iIntValue2];
                        if (animatorSet2 != null) {
                            animatorSet2.cancel();
                        }
                        float f = this.A00;
                        LAI lai3 = this.A04;
                        C6642NPn c6642NPn = new C6642NPn(lai3, iIntValue2, iA03);
                        if (iIntValue2 < 0) {
                            i = 0;
                        } else {
                            i = iIntValue2;
                            if (iIntValue2 > 2) {
                                i = 2;
                            }
                        }
                        float f2 = iPy.A05[i];
                        float f3 = iPy.A03[i];
                        float f4 = iPy.A04[i];
                        float f5 = iPy.A02[i];
                        float f6 = iPy.A00[i];
                        float f7 = iPy.A01[i];
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 6.2831855f);
                        valueAnimatorOfFloat2.setDuration(iPy.A09[i]);
                        valueAnimatorOfFloat2.setRepeatCount(-1);
                        valueAnimatorOfFloat2.setRepeatMode(2);
                        AbstractC1601L6u.A1C(valueAnimatorOfFloat2);
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 6.2831855f);
                        valueAnimatorOfFloat3.setDuration(iPy.A08[i]);
                        valueAnimatorOfFloat3.setRepeatCount(-1);
                        valueAnimatorOfFloat3.setRepeatMode(2);
                        AbstractC1601L6u.A1C(valueAnimatorOfFloat3);
                        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 6.2831855f);
                        valueAnimatorOfFloat4.setDuration(iPy.A0A[i]);
                        valueAnimatorOfFloat4.setRepeatCount(-1);
                        valueAnimatorOfFloat4.setRepeatMode(2);
                        AbstractC1601L6u.A1C(valueAnimatorOfFloat4);
                        valueAnimatorOfFloat2.addUpdateListener(new C5358Mn2(valueAnimatorOfFloat3, valueAnimatorOfFloat4, c6642NPn, iPy.A06[i] * f, f * 20.0f, f3, f2, iPy.A07[i] * f, f4, f * 75.0f, f * 15.0f, f5, f7, f6));
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                        animatorSetArr2[iIntValue2] = animatorSet3;
                        AnimatorSet animatorSet4 = animatorSetArr2[iIntValue2];
                        if (animatorSet4 != null) {
                            0Hq.A00(animatorSet4);
                        }
                        if (!this.A03.A03) {
                            FlA flA = new FlA(lai3, iA03, iIntValue2, 1);
                            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            Fv7.A15(valueAnimatorOfFloat5, 600L);
                            L7F.A01(valueAnimatorOfFloat5, flA, 33);
                            valueAnimatorArr2[iIntValue2] = valueAnimatorOfFloat5;
                            ValueAnimator valueAnimator5 = valueAnimatorArr2[iIntValue2];
                            if (valueAnimator5 != null) {
                                0Hq.A00(valueAnimator5);
                            }
                        }
                    }
                }
            }
        }
    }
}
