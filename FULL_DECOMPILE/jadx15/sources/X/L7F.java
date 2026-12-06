package X;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.smartcapture.components.DottedAlignmentView;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7F implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public final Object A00;

    public L7F(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static void A00(ValueAnimator valueAnimator, L7F l7f) {
        csz.A0n(valueAnimator);
        1PX r2 = (1PX) l7f.A00;
        Object animatedValue = valueAnimator.getAnimatedValue();
        csz.A0t(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        r2.A00(animatedValue);
    }

    public static void A01(ValueAnimator valueAnimator, Object obj, int i) {
        valueAnimator.addUpdateListener(new L7F(obj, i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws 0S4 {
        Object animatedValue;
        String str;
        float f;
        float f2;
        float f3;
        MMZ mmz;
        9A6 r1;
        1PX r2;
        switch (this.$t) {
            case 0:
                csz.A0n(valueAnimator);
                mmz = ((C4308MKf) this.A00).A02;
                r1 = mmz.A01();
                if (r1 != null) {
                    r1.setAlpha(4HX.A01(valueAnimator));
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(valueAnimator);
                mmz = ((C5718MuQ) this.A00).A02;
                r1 = mmz.A01();
                if (r1 != null) {
                    r1.setAlpha(4HX.A01(valueAnimator));
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(valueAnimator);
                ((Drawable) this.A00).setAlpha(4HX.A01(valueAnimator));
                return;
            case 3:
                csz.A0q(valueAnimator, 0);
                animatedValue = valueAnimator.getAnimatedValue();
                str = "null cannot be cast to non-null type kotlin.Float";
                if (animatedValue != null) {
                    float fFloatValue = ((Number) animatedValue).floatValue() * 4.0f;
                    int i = (int) fFloatValue;
                    float f4 = fFloatValue - i;
                    float[] fArr = LAS.A0W;
                    Interpolator interpolator = LAS.A0U;
                    int i2 = i % 5;
                    float f5 = fArr[i2];
                    int i3 = (i + 1) % 5;
                    float f6 = fArr[i3];
                    float interpolation = interpolator.getInterpolation(f4);
                    float f7 = (f5 * (1.0f - interpolation)) + (f6 * interpolation);
                    float[] fArr2 = LAS.A0X;
                    Interpolator interpolator2 = LAS.A0S;
                    float f8 = fArr2[i2];
                    float f9 = fArr2[i3];
                    float interpolation2 = interpolator2.getInterpolation(f4);
                    float f10 = (f8 * (1.0f - interpolation2)) + (f9 * interpolation2);
                    float[] fArr3 = LAS.A0V;
                    float f11 = fArr3[i2];
                    float f12 = fArr3[i3];
                    float interpolation3 = interpolator2.getInterpolation(f4);
                    LAS las = (LAS) this.A00;
                    las.A03 = ((f10 * 360.0f) + f7) - 90.0f;
                    las.A02 = (((f11 * (1.0f - interpolation3)) + (f12 * interpolation3)) - f10) * 360.0f;
                    las.invalidateSelf();
                    return;
                }
                csz.A0t(animatedValue, str);
                throw 0S4.createAndThrow();
            case 4:
                csz.A0n(valueAnimator);
                float fA00 = AbstractC1603L6w.A00(valueAnimator);
                float interpolation4 = LAS.A0T.getInterpolation(fA00);
                LAS las2 = (LAS) this.A00;
                if (las2.A0H) {
                    las2.A00(fA00);
                } else {
                    las2.A00(interpolation4 * 0.75f);
                }
                las2.invalidateSelf();
                return;
            case 5:
                csz.A0n(valueAnimator);
                LAS las3 = (LAS) this.A00;
                float fA01 = AbstractC1603L6w.A00(valueAnimator);
                Interpolator interpolator3 = LAS.A0S;
                las3.A00 = fA01;
                las3.A02 = fA01 * 360.0f;
                las3.invalidateSelf();
                return;
            case 6:
                csz.A0n(valueAnimator);
                ((TextView) this.A00).setTextSize(2, 4HX.A01(valueAnimator));
                return;
            case 7:
                csz.A0n(valueAnimator);
                LBS lbs = (LBS) this.A00;
                lbs.A00 = AbstractC1603L6w.A00(valueAnimator);
                lbs.invalidate();
                return;
            case 8:
                csz.A0n(valueAnimator);
                LBU lbu = (LBU) this.A00;
                lbu.A00 = AbstractC1603L6w.A00(valueAnimator);
                lbu.invalidate();
                return;
            case 9:
                A00(valueAnimator, this);
                return;
            case 10:
                A00(valueAnimator, this);
                return;
            case 11:
                csz.A0n(valueAnimator);
                1PX r3 = (1PX) this.A00;
                Object animatedValue2 = valueAnimator.getAnimatedValue("scale");
                csz.A0t(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                r3.A00(animatedValue2);
                return;
            case 12:
                A00(valueAnimator, this);
                return;
            case 13:
                A00(valueAnimator, this);
                return;
            case 14:
                csz.A0n(valueAnimator);
                LBW lbw = (LBW) this.A00;
                float fA02 = AbstractC1603L6w.A00(valueAnimator);
                int i4 = LBW.A06;
                lbw.A00 = fA02;
                lbw.invalidate();
                return;
            case 15:
                csz.A0n(valueAnimator);
                LBW lbw2 = (LBW) this.A00;
                int i5 = LBW.A06;
                C2352Lab c2352Lab = lbw2.A02;
                float fA03 = AbstractC1603L6w.A00(valueAnimator);
                PointF pointF = c2352Lab.A01;
                csz.A0n(pointF);
                C2352Lab c2352Lab2 = new C2352Lab();
                c2352Lab2.A01 = pointF;
                c2352Lab2.A00 = fA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lbw2.A02 = c2352Lab2;
                lbw2.invalidate();
                return;
            case 16:
                A00(valueAnimator, this);
                return;
            case 17:
                csz.A0n(valueAnimator);
                float fA04 = AbstractC1603L6w.A00(valueAnimator);
                View view = (View) this.A00;
                view.setScaleX(fA04);
                view.setScaleY(fA04);
                return;
            case 18:
                csz.A0n(valueAnimator);
                ((View) this.A00).setAlpha(AbstractC1603L6w.A00(valueAnimator));
                return;
            case 19:
                csz.A0n(valueAnimator);
                ((View) this.A00).setRotation(AbstractC1603L6w.A00(valueAnimator));
                return;
            case 20:
                csz.A0n(valueAnimator);
                float fA05 = AbstractC1603L6w.A00(valueAnimator);
                View view2 = (View) this.A00;
                view2.setScaleX(fA05);
                view2.setScaleY(fA05);
                return;
            case 21:
                csz.A0n(valueAnimator);
                float fA06 = AbstractC1603L6w.A00(valueAnimator);
                View view3 = (View) this.A00;
                view3.setScaleX(fA06);
                view3.setScaleY(fA06);
                return;
            case 22:
                csz.A0n(valueAnimator);
                ((View) this.A00).setTranslationX(AbstractC1603L6w.A00(valueAnimator));
                return;
            case 23:
                csz.A0n(valueAnimator);
                ((View) this.A00).setTranslationY(AbstractC1603L6w.A00(valueAnimator));
                return;
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            default:
                csz.A0q(valueAnimator, 0);
                r2 = (1PX) this.A00;
                animatedValue = valueAnimator.getAnimatedValue();
                str = "null cannot be cast to non-null type kotlin.Float";
                if (animatedValue != null) {
                    r2.A00(animatedValue);
                    return;
                }
                csz.A0t(animatedValue, str);
                throw 0S4.createAndThrow();
            case 30:
                csz.A0n(valueAnimator);
                Fv4.A1G((1PX) this.A00, (float) Math.rint(AbstractC1603L6w.A00(valueAnimator)));
                return;
            case 31:
                A00(valueAnimator, this);
                return;
            case 32:
                A00(valueAnimator, this);
                return;
            case 33:
                csz.A0n(valueAnimator);
                float fA07 = AbstractC1603L6w.A00(valueAnimator);
                ((fum) this.A00).invoke(Float.valueOf(0.6f * fA07), Float.valueOf((fA07 * 0.3f) + 0.7f));
                return;
            case 34:
                csz.A0n(valueAnimator);
                ((Function1) this.A00).invoke(AbstractC1600L6t.A0t(AbstractC1603L6w.A00(valueAnimator), 0.6f));
                return;
            case 35:
                csz.A0n(valueAnimator);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                View view4 = (View) this.A00;
                if (animatedFraction < 0.02f) {
                    f3 = animatedFraction / 0.02f;
                } else {
                    f3 = animatedFraction < 0.5f ? 1.0f : 1.0f - ((animatedFraction - 0.5f) / 0.5f);
                }
                view4.setAlpha(f3);
                return;
            case 36:
                csz.A0n(valueAnimator);
                ((View) this.A00).setRotation(AbstractC1603L6w.A00(valueAnimator));
                return;
            case 37:
                csz.A0n(valueAnimator);
                float animatedFraction2 = valueAnimator.getAnimatedFraction();
                float f13 = 1.2f;
                if (animatedFraction2 < 0.1f) {
                    f2 = (animatedFraction2 / 0.1f) * 1.2f;
                } else {
                    if (animatedFraction2 < 0.2f) {
                        f = ((animatedFraction2 - 0.1f) / 0.1f) * 0.2f;
                    } else {
                        f = ((animatedFraction2 - 0.2f) / 0.8f) * 0.75f;
                        f13 = 1.0f;
                    }
                    f2 = f13 - f;
                }
                View view5 = (View) this.A00;
                view5.setScaleX(f2);
                view5.setScaleY(f2);
                return;
            case 38:
                csz.A0n(valueAnimator);
                ((View) this.A00).setX(AbstractC1603L6w.A00(valueAnimator));
                return;
            case 39:
                csz.A0n(valueAnimator);
                ((View) this.A00).setY(AbstractC1603L6w.A00(valueAnimator));
                return;
            case 40:
                ((Drawable) this.A00).invalidateSelf();
                return;
            case 41:
                csz.A0n(valueAnimator);
                Object animatedValue3 = valueAnimator.getAnimatedValue("animation_property");
                csz.A0t(animatedValue3, 000.A00(5));
                int iA00 = 001.A00(animatedValue3);
                DottedAlignmentView dottedAlignmentView = (DottedAlignmentView) this.A00;
                if (iA00 != dottedAlignmentView.A02) {
                    dottedAlignmentView.A02 = iA00;
                    dottedAlignmentView.invalidate();
                    return;
                }
                return;
            case 42:
                csz.A0n(valueAnimator);
                r2 = (1PX) this.A00;
                animatedValue = valueAnimator.getAnimatedValue();
                str = "null cannot be cast to non-null type kotlin.Float";
                if (animatedValue != null) {
                    r2.A00(animatedValue);
                    return;
                }
                csz.A0t(animatedValue, str);
                throw 0S4.createAndThrow();
            case 43:
                csz.A0n(valueAnimator);
                ((Function1) this.A00).invoke(AbstractC1602L6v.A11(valueAnimator));
                return;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                A00(valueAnimator, this);
                return;
            case 45:
                csz.A0q(valueAnimator, 0);
                animatedValue = valueAnimator.getAnimatedValue();
                str = "null cannot be cast to non-null type kotlin.Float";
                if (animatedValue != null) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, ((Number) animatedValue).floatValue())) * 4.0f;
                    int i6 = (int) fMax;
                    float f14 = fMax - i6;
                    float[] fArr4 = C1660L9b.A0C;
                    Interpolator interpolator4 = C1660L9b.A0A;
                    float f15 = fArr4[i6];
                    int i7 = (i6 + 1) % 5;
                    float f16 = fArr4[i7];
                    float interpolation5 = interpolator4.getInterpolation(f14);
                    float f17 = (f15 * (1.0f - interpolation5)) + (f16 * interpolation5);
                    float[] fArr5 = C1660L9b.A0D;
                    Interpolator interpolator5 = C1660L9b.A09;
                    float f18 = fArr5[i6];
                    float f19 = fArr5[i7];
                    float interpolation6 = interpolator5.getInterpolation(f14);
                    float f20 = (f18 * (1.0f - interpolation6)) + (f19 * interpolation6);
                    float[] fArr6 = C1660L9b.A0B;
                    float f21 = fArr6[i6];
                    float f22 = fArr6[i7];
                    float interpolation7 = interpolator5.getInterpolation(f14);
                    C1660L9b c1660L9b = (C1660L9b) this.A00;
                    c1660L9b.A01 = ((f20 * 360.0f) + f17) - 90.0f;
                    c1660L9b.A00 = (((f21 * (1.0f - interpolation7)) + (f22 * interpolation7)) - f20) * 360.0f;
                    c1660L9b.invalidateSelf();
                    return;
                }
                csz.A0t(animatedValue, str);
                throw 0S4.createAndThrow();
            case 46:
                csz.A0q(valueAnimator, 0);
                animatedValue = valueAnimator.getAnimatedValue();
                str = "null cannot be cast to non-null type kotlin.Float";
                if (animatedValue != null) {
                    float fMax2 = Math.max(0.0f, Math.min(1.0f, ((Number) animatedValue).floatValue()));
                    float f23 = 4000.0f * fMax2;
                    float f24 = fMax2 * 360.0f;
                    float interpolation8 = 0.0f;
                    if (f23 >= 0.0f) {
                        if (f23 < 1333.0f) {
                            interpolation8 = L9Y.A0C.getInterpolation((f23 - 0.0f) / 1333.0f);
                        } else {
                            interpolation8 = 1.0f;
                            if (f23 >= 2000.0f && f23 < 3333.0f) {
                                interpolation8 = (L9Y.A0C.getInterpolation((f23 - 2000.0f) / 1333.0f) * 0.999f) + 0.001f;
                            }
                        }
                    }
                    float interpolation9 = 0.0f;
                    if (f23 >= 517.0f) {
                        if (f23 < 2000.0f) {
                            interpolation9 = L9Y.A0C.getInterpolation((f23 - 517.0f) / 1483.0f) * 0.999f;
                        } else if (f23 >= 2517.0f) {
                            if (f23 < 4000.0f) {
                                interpolation9 = L9Y.A0C.getInterpolation((f23 - 2517.0f) / 1483.0f);
                            } else {
                                interpolation9 = 1.0f;
                            }
                        }
                    }
                    L9Y l9y = (L9Y) this.A00;
                    Interpolator interpolator6 = L9Y.A0D;
                    l9y.A01 = ((interpolation9 * 360.0f) + f24) - 90.0f;
                    l9y.A00 = (interpolation8 - interpolation9) * 360.0f;
                    l9y.invalidateSelf();
                    return;
                }
                csz.A0t(animatedValue, str);
                throw 0S4.createAndThrow();
            case 47:
                csz.A0n(valueAnimator);
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                csz.A0t(animatedValue4, 000.A00(5));
                Number number = (Number) animatedValue4;
                int iIntValue = number.intValue();
                MQ3 mq3 = (MQ3) this.A00;
                if (iIntValue <= AbstractC1602L6v.A0C(mq3.A06)) {
                    mq3.A05.A03(number);
                    mq3.A09.A02(number);
                    return;
                }
                return;
            case 48:
                A00(valueAnimator, this);
                return;
            case 49:
                csz.A0n(valueAnimator);
                Object animatedValue5 = valueAnimator.getAnimatedValue();
                csz.A0t(animatedValue5, 000.A00(5));
                Fv3.A1Y(this.A00, animatedValue5);
                return;
        }
    }
}
