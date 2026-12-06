package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7Y extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A01;

    public L7Y() {
        super("TypingDotsComponent");
    }

    public static FxA A04(1PS r2) {
        return new FxA(r2, new L7Y());
    }

    public /* bridge */ /* synthetic */ 51q A0j() {
        return new C5725MuX();
    }

    public void A0k(1PS r5) {
        int i = this.A00;
        boolean z = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        Boolean boolValueOf = Boolean.valueOf(z);
        1Qq r1 = r5.A04;
        ((C5725MuX) (r1 != null ? r1.A07 : 1Nm.A02(r5))).A01 = numValueOf;
        ((C5725MuX) (r1 != null ? r1.A07 : 1Nm.A02(r5))).A00 = boolValueOf;
    }

    public void A0n(51q r2, 51q r3) {
        C5725MuX c5725MuX = (C5725MuX) r2;
        C5725MuX c5725MuX2 = (C5725MuX) r3;
        c5725MuX.A00 = c5725MuX2.A00;
        c5725MuX.A01 = c5725MuX2.A01;
    }

    public void A0q(1PS r4, 1OT r5, 1Oh r6, 1Nv r7, int i, int i2) {
        csz.A0n(r4);
        csz.A0h(r7);
        Context context = r4.A0B;
        csz.A0n(context);
        int iA00 = 0AL.A00(context, 2.0f);
        int iA01 = 0AL.A00(context, 6.0f) * 4;
        r7.A01 = (iA00 * 2) + iA01;
        r7.A00 = iA01;
    }

    public void A0s(1PS r16, 1Oh r17, Object obj) {
        float f;
        AnimatorSet animatorSet;
        C1636L8d c1636L8d = (C1636L8d) obj;
        1Qq r0 = r16.A04;
        int iIntValue = ((C5725MuX) (r0 != null ? r0.A07 : 1Nm.A02(r16))).A01.intValue();
        1Qq r1 = r16.A04;
        boolean zBooleanValue = ((C5725MuX) (r1 != null ? r1.A07 : 1Nm.A02(r16))).A00.booleanValue();
        csz.A0q(c1636L8d, 1);
        View viewA00 = C1636L8d.A00(c1636L8d, 2131432143);
        View viewA01 = C1636L8d.A00(c1636L8d, 2131432144);
        View viewA02 = C1636L8d.A00(c1636L8d, 2131432145);
        C1636L8d.A01(viewA00, iIntValue);
        C1636L8d.A01(viewA01, iIntValue);
        C1636L8d.A01(viewA02, iIntValue);
        if (zBooleanValue) {
            AnimatorSet animatorSet2 = c1636L8d.A00;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            c1636L8d.A01 = (C1637L8e) 190.A03(131123);
            View viewA03 = C1636L8d.A00(c1636L8d, 2131432143);
            View viewA04 = C1636L8d.A00(c1636L8d, 2131432144);
            View viewA05 = C1636L8d.A00(c1636L8d, 2131432145);
            if (c1636L8d.A01 == null) {
                throw 001.A0P();
            }
            int iA00 = 0AL.A00(18l.A08(viewA03), 6.0f);
            float[] fArr = MW4.A00;
            float[] fArr2 = new float[98];
            int i = 0;
            do {
                f = iA00;
                fArr2[i] = fArr[i] * f;
                i++;
            } while (i < 98);
            float[] fArr3 = MW4.A01;
            float[] fArr4 = new float[98];
            int i2 = 0;
            do {
                fArr4[i2] = fArr3[i2] * f;
                i2++;
            } while (i2 < 98);
            float[] fArr5 = MW4.A02;
            float[] fArr6 = new float[98];
            int i3 = 0;
            do {
                fArr6[i3] = fArr5[i3] * f;
                i3++;
            } while (i3 < 98);
            float[][] fArr7 = {fArr2, fArr4, fArr6};
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.setDuration(1633L);
            animatorSet3.addListener(new L8Z(animatorSet3, 10));
            ObjectAnimator objectAnimatorA00 = C1637L8e.A00(viewA03, fArr7[0]);
            ObjectAnimator objectAnimatorA01 = C1637L8e.A00(viewA04, fArr7[1]);
            ObjectAnimator objectAnimatorA02 = C1637L8e.A00(viewA05, fArr7[2]);
            animatorSet3.playTogether(objectAnimatorA00, objectAnimatorA01, objectAnimatorA02);
            animatorSet3.addListener(new Nmj(5, objectAnimatorA00, objectAnimatorA01, objectAnimatorA02));
            c1636L8d.A00 = animatorSet3;
            if (!c1636L8d.isAttachedToWindow() || (animatorSet = c1636L8d.A00) == null) {
                return;
            }
            0Hq.A00(animatorSet);
        }
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                L7Y l7y = (L7Y) r5;
                if (this.A00 != l7y.A00 || this.A01 != l7y.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        C1636L8d c1636L8d = new C1636L8d(context, null);
        AbstractC1601L6u.A0F(c1636L8d).inflate(2132805201, c1636L8d);
        c1636L8d.setGravity(17);
        return c1636L8d;
    }
}
