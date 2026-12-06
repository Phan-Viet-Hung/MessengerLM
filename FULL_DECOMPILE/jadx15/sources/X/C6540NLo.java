package X;

import android.animation.ValueAnimator;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NLo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6540NLo extends Vuw implements Function0 {
    public final /* synthetic */ Function1 $advanceToNext;
    public final /* synthetic */ C2439Lc0 $pile;
    public final /* synthetic */ C4629MXd $ringController;
    public final /* synthetic */ 2np $ringFractionRef;
    public final /* synthetic */ 2Vu $ringPaused;
    public final /* synthetic */ 2np $ringSnapKeyRef;
    public final /* synthetic */ 2np $ringTimerRef;
    public final /* synthetic */ int $snapCount;
    public final /* synthetic */ 2Vu $snapIndex;
    public final /* synthetic */ boolean $timerRunning;
    public final /* synthetic */ C3583LvQ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6540NLo(2np r2, 2np r3, 2np r4, 2Vu r5, 2Vu r6, C3583LvQ c3583LvQ, C2439Lc0 c2439Lc0, C4629MXd c4629MXd, Function1 function1, int i, boolean z) {
        super(0);
        this.this$0 = c3583LvQ;
        this.$snapIndex = r5;
        this.$ringSnapKeyRef = r2;
        this.$ringFractionRef = r3;
        this.$timerRunning = z;
        this.$ringPaused = r6;
        this.$ringController = c4629MXd;
        this.$pile = c2439Lc0;
        this.$snapCount = i;
        this.$ringTimerRef = r4;
        this.$advanceToNext = function1;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    public /* bridge */ /* synthetic */ Object invoke() {
        long jIntValue;
        String str;
        Integer num;
        String strA0J = 002.A0J(this.$snapIndex.getValue(), ":", 001.A0u(this.this$0.A0C.A02));
        if (!csz.areEqual(Fv3.A0u(this.$ringSnapKeyRef), strA0J)) {
            this.$ringSnapKeyRef.A03(strA0J);
            this.$ringFractionRef.A03(7Bs.A0d());
        }
        if (!this.$timerRunning || 4HX.A1X(this.$ringPaused)) {
            C4629MXd c4629MXd = this.$ringController;
            float fA06 = AbstractC1602L6v.A06(this.$ringFractionRef);
            c4629MXd.A00 = fA06;
            LAZ laz = c4629MXd.A01;
            if (laz != null) {
                laz.A01(fA06);
            }
            return null;
        }
        float fA07 = AbstractC1602L6v.A06(this.$ringFractionRef);
        C4629MXd c4629MXd2 = this.$ringController;
        c4629MXd2.A00 = fA07;
        LAZ laz2 = c4629MXd2.A01;
        if (laz2 != null) {
            laz2.A01(fA07);
        }
        Lc5 lc5 = (Lc5) QJb.A13(this.$pile.A06, 1Zw.A04(Fv7.A04(this.$snapIndex), 0, this.$snapCount - 1));
        if (lc5 == null || (str = lc5.A09) == null || QJX.A19(str)) {
            jIntValue = 10000;
        } else {
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null || (num = lc5.A02) == null) {
                jIntValue = 10000;
            } else {
                jIntValue = num.intValue();
                if (jIntValue < 1000) {
                    jIntValue = 1000;
                }
            }
        }
        long j = (long) (jIntValue * fA07);
        if (j < 1) {
            j = 1;
        }
        1xf r7 = new 1xf();
        2np r6 = this.$ringTimerRef;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fA07, 0.0f);
        C4629MXd c4629MXd3 = this.$ringController;
        2np r3 = this.$ringFractionRef;
        Function1 function1 = this.$advanceToNext;
        valueAnimatorOfFloat.setDuration(j);
        AbstractC1601L6u.A1C(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addUpdateListener(new C5352Mmw(r3, c4629MXd3, 0));
        valueAnimatorOfFloat.addListener(new QPh(function1, r7, 0));
        0Hq.A00(valueAnimatorOfFloat);
        r6.A03(valueAnimatorOfFloat);
        return C1629L7w.A00(this.$ringTimerRef, 77);
    }
}
