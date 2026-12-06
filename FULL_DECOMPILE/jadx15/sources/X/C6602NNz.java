package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6602NNz extends Vuw implements Function1 {
    public final /* synthetic */ 1PX $flyAlpha;
    public final /* synthetic */ 2np $flyAnimatorRef;
    public final /* synthetic */ 1PX $flyOffsetX;
    public final /* synthetic */ 1PX $flyOffsetY;
    public final /* synthetic */ 2Vu $flyingIndex;
    public final /* synthetic */ boolean $isInFeedInstantNuxActive;
    public final /* synthetic */ Function1 $markFrontSnapSeen;
    public final /* synthetic */ C2439Lc0 $pile;
    public final /* synthetic */ int $snapCount;
    public final /* synthetic */ 2Vu $snapIndex;
    public final /* synthetic */ int $tileLengthPx;
    public final /* synthetic */ C3583LvQ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6602NNz(1PX r2, 1PX r3, 1PX r4, 2np r5, 2Vu r6, 2Vu r7, C3583LvQ c3583LvQ, C2439Lc0 c2439Lc0, Function1 function1, int i, int i2, boolean z) {
        super(1);
        this.$isInFeedInstantNuxActive = z;
        this.$flyAnimatorRef = r5;
        this.$snapIndex = r6;
        this.$snapCount = i;
        this.$pile = c2439Lc0;
        this.$flyOffsetX = r2;
        this.$flyOffsetY = r3;
        this.$flyAlpha = r4;
        this.$flyingIndex = r7;
        this.$markFrontSnapSeen = function1;
        this.$tileLengthPx = i2;
        this.this$0 = c3583LvQ;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Animator animatorA07;
        Function1 function1;
        if (!this.$isInFeedInstantNuxActive && (((animatorA07 = AbstractC1601L6u.A07(this.$flyAnimatorRef)) == null || !animatorA07.isRunning()) && Fv7.A04(this.$snapIndex) < this.$snapCount)) {
            int iA04 = Fv7.A04(this.$snapIndex);
            Lc5 lc5 = (Lc5) QJb.A13(this.$pile.A06, iA04);
            if (lc5 != null && (function1 = this.this$0.A0T) != null) {
                function1.invoke(lc5.A06);
            }
            1PX r0 = this.$flyOffsetX;
            Float fA0i = ANR.A0i();
            r0.A00(fA0i);
            this.$flyOffsetY.A00(fA0i);
            Fv4.A1G(this.$flyAlpha, 1.0f);
            L88.A00(this.$flyingIndex, iA04, 5);
            L88.A00(this.$snapIndex, this.$snapCount, 6);
            Fv3.A1Z(this.$markFrontSnapSeen, iA04 + 1);
            float f = this.$tileLengthPx * 1.2f;
            2np r4 = this.$flyAnimatorRef;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            1PX r7 = this.$flyOffsetX;
            1PX r8 = this.$flyOffsetY;
            1PX r9 = this.$flyAlpha;
            2Vu r2 = this.$flyingIndex;
            valueAnimatorOfFloat.setDuration(600L);
            AbstractC1601L6u.A1B(valueAnimatorOfFloat);
            valueAnimatorOfFloat.addUpdateListener(new RsY(r7, r8, r9, f, 0));
            C1677L9t.A00(valueAnimatorOfFloat, r2, 5);
            0Hq.A00(valueAnimatorOfFloat);
            r4.A03(valueAnimatorOfFloat);
        }
        return Unit.INSTANCE;
    }
}
