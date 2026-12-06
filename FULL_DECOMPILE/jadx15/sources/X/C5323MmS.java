package X;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* JADX INFO: renamed from: X.MmS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5323MmS {
    public static final C5323MmS A03 = new C5323MmS();
    public static final int[] A05 = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] A04 = {R.attr.state_enabled};
    public static final Interpolator A02 = MW6.A03;
    public static final Interpolator A00 = MW6.A00;
    public static final Interpolator A01 = MW6.A01;

    public static final ObjectAnimator A00(Interpolator interpolator, String str, float f, long j) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setInterpolator(interpolator);
        objectAnimator.setPropertyName(str);
        objectAnimator.setFloatValues(AbstractC1600L6t.A1b(f, 1));
        objectAnimator.setDuration(j);
        return objectAnimator;
    }

    private final ObjectAnimator A01(C5237MkH c5237MkH, String str) {
        ObjectAnimator objectAnimatorA00 = A00(A02, str, c5237MkH.A07.value, 0L);
        if (c5237MkH.A0A) {
            C1677L9t.A00(objectAnimatorA00, c5237MkH, 1);
        }
        return objectAnimatorA00;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0123  */
    public static final StateListAnimator A02(StateListDrawable stateListDrawable, LGO lgo, C5237MkH c5237MkH, 1PS r18, Boolean bool) {
        AnimatorSet.Builder builderPlay;
        csz.A0n(r18);
        C5323MmS c5323MmS = A03;
        AnimatorSet.Builder builderPlay2 = null;
        if (c5237MkH == null && lgo == null) {
            return null;
        }
        StateListAnimator stateListAnimator = new StateListAnimator();
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        MobileConfigUnsafeContext mobileConfigUnsafeContextA0S = AbstractC1603L6w.A0S();
        long tapTimeout = (bool == null || bool.booleanValue()) ? ViewConfiguration.getTapTimeout() : 0L;
        if (lgo == null || stateListDrawable == null) {
            builderPlay = null;
        } else {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = mobileConfigUnsafeContextA0S;
            if (mobileConfigUnsafeContext.BA3(72339837813985529L)) {
                int alpha = stateListDrawable.getAlpha();
                animatorSet.addListener(new VyX(stateListDrawable, alpha, 3));
                int iC7V = (int) mobileConfigUnsafeContext.C7V(72621312790626963L);
                long jC7V = tapTimeout + ((long) ((int) mobileConfigUnsafeContext.C7V(72621312790561426L)));
                long jC7V2 = (int) mobileConfigUnsafeContext.C7V(72621312790495889L);
                Interpolator interpolator = MW6.A02;
                ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(alpha, iC7V);
                valueAnimatorA08.setDuration(jC7V2);
                valueAnimatorA08.setStartDelay(jC7V);
                valueAnimatorA08.setInterpolator(interpolator);
                L7F.A01(valueAnimatorA08, stateListDrawable, 2);
                valueAnimatorA08.addListener(new C1676L9s(stateListDrawable, iC7V));
                builderPlay2 = animatorSet.play(valueAnimatorA08);
                Interpolator interpolator2 = A00;
                ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A08(iC7V, alpha);
                valueAnimatorA09.setDuration(100L);
                valueAnimatorA09.setStartDelay(0L);
                valueAnimatorA09.setInterpolator(interpolator2);
                L7F.A01(valueAnimatorA09, stateListDrawable, 2);
                valueAnimatorA09.addListener(new C1676L9s(stateListDrawable, alpha));
                builderPlay = animatorSet2.play(valueAnimatorA09);
            } else {
                builderPlay = null;
            }
        }
        if (c5237MkH != null) {
            ObjectAnimator objectAnimatorA01 = c5323MmS.A01(c5237MkH, "scaleX");
            AnimatorSet.Builder builderWith = (builderPlay2 != null ? builderPlay2.with(objectAnimatorA01) : animatorSet.play(objectAnimatorA01)).with(c5323MmS.A01(c5237MkH, "scaleY"));
            Interpolator interpolator3 = A02;
            ObjectAnimator objectAnimatorA00 = A00(interpolator3, "scaleX", 1.0f, 100L);
            AnimatorSet.Builder builderWith2 = (builderPlay != null ? builderPlay.with(objectAnimatorA00) : animatorSet2.play(objectAnimatorA00)).with(A00(interpolator3, "scaleY", 1.0f, 100L));
            if (AbstractC4865Mcw.A01(c5237MkH.A09)) {
                Context context = r18.A0B;
                5eT r6 = c5237MkH.A06;
                float fA00 = C2499LdA.A00(context, r6, r18);
                Interpolator interpolator4 = A01;
                builderWith.with(A00(interpolator4, "elevation", fA00, 0L));
                builderWith2.with(A00(interpolator4, "elevation", 0AL.A00(context, C5237MkH.A00(r6, r18)), 100L));
            }
        }
        stateListAnimator.addState(A05, animatorSet);
        stateListAnimator.addState(A04, animatorSet2);
        return stateListAnimator;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x008a  */
    /* JADX WARN: Code duplicated, block: B:17:0x00ba  */
    public static final StateListAnimator A03(LGO lgo, C5237MkH c5237MkH, 1PS r15, 9A6 r16, Boolean bool) {
        int iA01;
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderPlay2;
        csz.A0q(r15, 0);
        StateListAnimator stateListAnimator = new StateListAnimator();
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        long tapTimeout = (bool == null || bool.booleanValue()) ? ViewConfiguration.getTapTimeout() : 0L;
        C5323MmS c5323MmS = A03;
        MDT mdt = lgo.A02;
        Integer num = lgo.A03;
        int iOrdinal = mdt.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 4) {
                iA01 = 1xk.A06(AbstractC4472MQx.A00(num), 38);
            }
            Interpolator interpolator = A00;
            ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(0, 255);
            valueAnimatorA08.setDuration(0L);
            valueAnimatorA08.setStartDelay(tapTimeout);
            valueAnimatorA08.setInterpolator(interpolator);
            L7F.A01(valueAnimatorA08, r16, 2);
            valueAnimatorA08.addListener(new C1676L9s(r16, 255));
            builderPlay = animatorSet.play(valueAnimatorA08);
            csz.A0a(builderPlay);
            ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A08(255, 0);
            valueAnimatorA09.setDuration(100L);
            valueAnimatorA09.setStartDelay(0L);
            valueAnimatorA09.setInterpolator(interpolator);
            L7F.A01(valueAnimatorA09, r16, 2);
            valueAnimatorA09.addListener(new C1676L9s(r16, 0));
            C1677L9t.A00(valueAnimatorA09, r16, 2);
            builderPlay2 = animatorSet2.play(valueAnimatorA09);
            csz.A0a(builderPlay2);
            if (c5237MkH != null) {
                builderPlay.with(c5323MmS.A01(c5237MkH, "scaleX")).with(c5323MmS.A01(c5237MkH, "scaleY"));
                Interpolator interpolator2 = A02;
                builderPlay2.with(A00(interpolator2, "scaleX", 1.0f, 100L)).with(A00(interpolator2, "scaleY", 1.0f, 100L));
                if (AbstractC4865Mcw.A01(c5237MkH.A09)) {
                    Context context = r15.A0B;
                    5eT r13 = c5237MkH.A06;
                    float fA00 = C2499LdA.A00(context, r13, r15);
                    Interpolator interpolator3 = A01;
                    builderPlay.with(A00(interpolator3, "elevation", fA00, 0L));
                    builderPlay2.with(A00(interpolator3, "elevation", 0AL.A00(context, C5237MkH.A00(r13, r15)), 100L));
                }
            }
            stateListAnimator.addState(A05, animatorSet);
            stateListAnimator.addState(A04, animatorSet2);
            return stateListAnimator;
        }
        iA01 = Fv5.A01(1js.A1A, r15);
        if (iA01 != 0) {
            r16.setColor(iA01);
        }
        Interpolator interpolator4 = A00;
        ValueAnimator valueAnimatorA010 = AbstractC1601L6u.A08(0, 255);
        valueAnimatorA010.setDuration(0L);
        valueAnimatorA010.setStartDelay(tapTimeout);
        valueAnimatorA010.setInterpolator(interpolator4);
        L7F.A01(valueAnimatorA010, r16, 2);
        valueAnimatorA010.addListener(new C1676L9s(r16, 255));
        builderPlay = animatorSet.play(valueAnimatorA010);
        csz.A0a(builderPlay);
        ValueAnimator valueAnimatorA011 = AbstractC1601L6u.A08(255, 0);
        valueAnimatorA011.setDuration(100L);
        valueAnimatorA011.setStartDelay(0L);
        valueAnimatorA011.setInterpolator(interpolator4);
        L7F.A01(valueAnimatorA011, r16, 2);
        valueAnimatorA011.addListener(new C1676L9s(r16, 0));
        C1677L9t.A00(valueAnimatorA011, r16, 2);
        builderPlay2 = animatorSet2.play(valueAnimatorA011);
        csz.A0a(builderPlay2);
        if (c5237MkH != null) {
            builderPlay.with(c5323MmS.A01(c5237MkH, "scaleX")).with(c5323MmS.A01(c5237MkH, "scaleY"));
            Interpolator interpolator5 = A02;
            builderPlay2.with(A00(interpolator5, "scaleX", 1.0f, 100L)).with(A00(interpolator5, "scaleY", 1.0f, 100L));
            if (AbstractC4865Mcw.A01(c5237MkH.A09)) {
                Context context2 = r15.A0B;
                5eT r14 = c5237MkH.A06;
                float fA01 = C2499LdA.A00(context2, r14, r15);
                Interpolator interpolator6 = A01;
                builderPlay.with(A00(interpolator6, "elevation", fA01, 0L));
                builderPlay2.with(A00(interpolator6, "elevation", 0AL.A00(context2, C5237MkH.A00(r14, r15)), 100L));
            }
        }
        stateListAnimator.addState(A05, animatorSet);
        stateListAnimator.addState(A04, animatorSet2);
        return stateListAnimator;
    }

    public static final StateListDrawable A04(LGO lgo, 1PS r7) {
        int iA01;
        csz.A0q(r7, 0);
        if (lgo == null) {
            return null;
        }
        9A6 r3 = lgo.A00();
        StateListDrawable stateListDrawable = new StateListDrawable();
        MDT mdt = lgo.A02;
        Integer num = lgo.A03;
        int iOrdinal = mdt.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 4) {
                iA01 = 1xk.A06(AbstractC4472MQx.A00(num), 38);
            }
            r3.setAlpha(255);
            stateListDrawable.addState(A05, r3);
            stateListDrawable.setEnterFadeDuration(0);
            stateListDrawable.setExitFadeDuration(100);
            return stateListDrawable;
        }
        iA01 = Fv5.A01(1js.A1A, r7);
        if (iA01 != 0) {
            r3.setColor(iA01);
        }
        r3.setAlpha(255);
        stateListDrawable.addState(A05, r3);
        stateListDrawable.setEnterFadeDuration(0);
        stateListDrawable.setExitFadeDuration(100);
        return stateListDrawable;
    }
}
