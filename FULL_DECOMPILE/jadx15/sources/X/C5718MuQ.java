package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MuQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5718MuQ implements 5Uo, 5io {
    public AnimatorSet A00;
    public C4308MKf A01;
    public MMZ A02;
    public C5237MkH A03;
    public 1PS A04;
    public 5nA A05;
    public 5nA A06;
    public 5nA A07;
    public Boolean A08;
    public Runnable A09;
    public 0V3 A0A;
    public boolean A0B;

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    public static final void A00(View view, C5718MuQ c5718MuQ, MMZ mmz) {
        float f;
        MDE mdeA01;
        if (view.isAttachedToWindow()) {
            c5718MuQ.A0B = true;
            if (mmz != null) {
                9A6 r1 = mmz.A01();
                if (mmz.A02) {
                    view.setForeground(r1);
                }
                if (r1 != null) {
                    r1.setAlpha(mmz.A00(view));
                }
            }
            C5237MkH c5237MkH = c5718MuQ.A03;
            if (c5237MkH != null) {
                SlB slB = (SlB) 19I.A0F(new C5036Mfn(c5718MuQ.A04).A01);
                if (!c5237MkH.A0B || !AbstractC4865Mcw.A00(c5237MkH.A09)) {
                    if (slB == null || !AbstractC4865Mcw.A00(c5237MkH.A09)) {
                        f = 1.0f;
                    } else {
                        mdeA01 = C5237MkH.A01(AbstractC1600L6t.A02(view) / slB.A06());
                    }
                    view.setScaleX(f);
                    view.setScaleY(f);
                    if (AbstractC4865Mcw.A01(c5237MkH.A09)) {
                        1PS r2 = c5718MuQ.A04;
                        view.setElevation(C2499LdA.A00(r2.A0B, c5237MkH.A06, r2));
                    }
                }
                mdeA01 = c5237MkH.A07;
                f = mdeA01.value;
                view.setScaleX(f);
                view.setScaleY(f);
                if (AbstractC4865Mcw.A01(c5237MkH.A09)) {
                    1PS r3 = c5718MuQ.A04;
                    view.setElevation(C2499LdA.A00(r3.A0B, c5237MkH.A06, r3));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006e A[PHI: r1
      0x006e: PHI (r1v14 android.animation.AnimatorSet) = (r1v12 android.animation.AnimatorSet), (r1v10 android.animation.AnimatorSet) binds: [B:63:0x0150, B:37:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    private final boolean A01(1PO r12) {
        AnimatorSet.Builder builderPlay;
        ArrayList<Animator> childAnimations;
        if (this.A00 == null) {
            this.A00 = new AnimatorSet();
        }
        MMZ mmz = this.A02;
        MobileConfigUnsafeContext mobileConfigUnsafeContextA0h = AbstractC1602L6v.A0h();
        int iA05 = AbstractC1601L6u.A05(r12);
        if (iA05 == 0) {
            if (mmz != null && 18k.A1Y(mobileConfigUnsafeContextA0h, 72339837813985529L)) {
                View viewA01 = r12.A01();
                C4308MKf c4308MKf = new C4308MKf();
                c4308MKf.A02 = mmz;
                c4308MKf.A01 = viewA01;
                MobileConfigUnsafeContext mobileConfigUnsafeContextA0h2 = AbstractC1602L6v.A0h();
                long jC7V = mobileConfigUnsafeContextA0h2.C7V(72621312790495889L);
                if (jC7V < 0) {
                    jC7V = 0;
                } else if (jC7V > 10000) {
                    jC7V = 10000;
                }
                int iC7V = (int) mobileConfigUnsafeContextA0h2.C7V(72621312790626963L);
                if (iC7V < 0) {
                    iC7V = 0;
                } else if (iC7V > 255) {
                    iC7V = 255;
                }
                ValueAnimator duration = AbstractC1601L6u.A08(c4308MKf.A02.A00(c4308MKf.A01), iC7V).setDuration(jC7V);
                duration.setInterpolator(MW6.A02);
                L7F.A01(duration, c4308MKf, 0);
                duration.addListener(new VyX(c4308MKf, iC7V, 1));
                c4308MKf.A00 = duration;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = c4308MKf;
                int iA09 = 18k.A09(AbstractC1602L6v.A0h(), 72621312790561426L);
                ValueAnimator valueAnimator = c4308MKf.A00;
                if (iA09 < 0) {
                    iA09 = 0;
                } else if (iA09 > 5000) {
                    iA09 = 5000;
                }
                valueAnimator.setStartDelay(iA09);
                0Hq.A00(valueAnimator);
            }
            AnimatorSet animatorSet = this.A00;
            if (animatorSet != null && animatorSet.isRunning()) {
                animatorSet.cancel();
            }
            Boolean bool = this.A08;
            if (bool != null && !bool.booleanValue()) {
                A00(r12.A01(), this, mmz);
                return false;
            }
            this.A0B = false;
            this.A00 = new AnimatorSet();
            View viewA02 = r12.A01();
            Runnable runnable = this.A09;
            if (runnable != null) {
                viewA02.removeCallbacks(runnable);
                this.A09 = null;
            }
            this.A09 = new NB5(this, mmz, r12);
            r12.A01().postDelayed(this.A09, ViewConfiguration.getTapTimeout());
            return false;
        }
        if (iA05 != 1) {
            if (iA05 == 2) {
                View viewA03 = r12.A01();
                Runnable runnable2 = this.A09;
                if (runnable2 != null) {
                    viewA03.removeCallbacks(runnable2);
                    this.A09 = null;
                    return false;
                }
            } else if (iA05 == 3) {
                View viewA04 = r12.A01();
                Runnable runnable3 = this.A09;
                if (runnable3 != null) {
                    viewA04.removeCallbacks(runnable3);
                    this.A09 = null;
                }
            }
            return false;
        }
        if (this.A09 != null) {
            View viewA05 = r12.A01();
            Runnable runnable4 = this.A09;
            if (runnable4 != null) {
                viewA05.removeCallbacks(runnable4);
                this.A09 = null;
            }
            A00(r12.A01(), this, mmz);
        }
        if (this.A01 != null && 18k.A1Y(mobileConfigUnsafeContextA0h, 72339837813985529L)) {
            C4308MKf c4308MKf2 = this.A01;
            if (c4308MKf2 != null) {
                c4308MKf2.A00.cancel();
            }
            this.A01 = null;
        }
        Boolean bool2 = this.A08;
        if ((bool2 != null && !bool2.booleanValue()) || this.A0B) {
            AnimatorSet animatorSet2 = this.A00;
            if (animatorSet2 == null || (childAnimations = animatorSet2.getChildAnimations()) == null || !(!childAnimations.isEmpty())) {
                MMZ mmz2 = this.A02;
                if ((mmz2 != null ? mmz2.A01() : null) != null) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = mobileConfigUnsafeContextA0h;
                    ValueAnimator duration2 = AbstractC1601L6u.A08(mobileConfigUnsafeContext.BA3(72339837813985529L) ? (int) mobileConfigUnsafeContext.C7V(72621312790626963L) : mmz2.A00(r12.A01()), 0).setDuration(100L);
                    duration2.setInterpolator(MW6.A00);
                    L7F.A01(duration2, this, 1);
                    C1677L9t.A00(duration2, this, 0);
                    AnimatorSet animatorSet3 = this.A00;
                    if (animatorSet3 != null) {
                        animatorSet3.play(duration2);
                    }
                }
                C5237MkH c5237MkH = this.A03;
                if (c5237MkH != null) {
                    View viewA06 = r12.A01();
                    1PS r4 = this.A04;
                    ObjectAnimator duration3 = ObjectAnimator.ofFloat(viewA06, "scaleX", c5237MkH.A02(r4)).setDuration(100L);
                    csz.A0a(duration3);
                    duration3.addListener(new C1675L9r(this, r12, 0));
                    Interpolator interpolator = MW6.A03;
                    duration3.setInterpolator(interpolator);
                    ObjectAnimator duration4 = ObjectAnimator.ofFloat(r12.A01(), "scaleY", c5237MkH.A02(r4)).setDuration(100L);
                    csz.A0a(duration4);
                    duration4.addListener(new C1675L9r(this, r12, 1));
                    duration4.setInterpolator(interpolator);
                    AnimatorSet animatorSet4 = this.A00;
                    if (animatorSet4 != null && (builderPlay = animatorSet4.play(duration3)) != null) {
                        builderPlay.with(duration4);
                    }
                    if (AbstractC4865Mcw.A01(c5237MkH.A09)) {
                        int iA00 = 0AL.A00(r4.A0B, C5237MkH.A00(c5237MkH.A06, r4));
                        ObjectAnimator duration5 = ObjectAnimator.ofFloat(r12.A01(), "elevation", iA00).setDuration(100L);
                        csz.A0a(duration5);
                        duration5.addListener(new VyX(r12, iA00, 2));
                        duration5.setInterpolator(MW6.A01);
                        AnimatorSet animatorSet5 = this.A00;
                        if (animatorSet5 != null) {
                            animatorSet5.play(duration5);
                        }
                    }
                }
                animatorSet2 = this.A00;
                if (animatorSet2 != null) {
                    0Hq.A00(animatorSet2);
                }
            } else {
                0Hq.A00(animatorSet2);
            }
        }
        this.A0B = false;
        return false;
    }

    public Object AiM(5nA r4, Object obj) {
        9A6 r0;
        boolean zA01;
        csz.A0o(obj);
        if (obj instanceof 1PO) {
            C5719MuR c5719MuR = (C5719MuR) this.A0A.getValue();
            if (c5719MuR != null) {
                1PO r5 = (1PO) obj;
                zA01 = c5719MuR.A01(r5);
                A01(r5);
            } else {
                zA01 = A01((1PO) obj);
                5nA r1 = this.A07;
                if (r1 != null) {
                    return r1.A00(obj);
                }
            }
            return Boolean.valueOf(zA01);
        }
        if (!(obj instanceof 1PN)) {
            return null;
        }
        AnimatorSet animatorSet = this.A00;
        if (animatorSet != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.A00 = null;
        MMZ mmz = this.A02;
        if (mmz != null && (r0 = mmz.A01()) != null) {
            r0.setAlpha(0);
        }
        this.A0B = false;
        return null;
    }

    public 5Uo BeA() {
        return this;
    }
}
