package X;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNE extends Vuw implements Function1 {
    public final /* synthetic */ C5306Mm3 $advanceTapGate;
    public final /* synthetic */ float $frontCardInsetPx;
    public final /* synthetic */ 2np $hostTouchDownRef;
    public final /* synthetic */ 2np $hostWhitespaceTapRef;
    public final /* synthetic */ int $prefetchCardSizePx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNE(2np r2, 2np r3, C5306Mm3 c5306Mm3, float f, int i) {
        super(1);
        this.$prefetchCardSizePx = i;
        this.$frontCardInsetPx = f;
        this.$hostTouchDownRef = r2;
        this.$hostWhitespaceTapRef = r3;
        this.$advanceTapGate = c5306Mm3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        2np r0;
        C5306Mm3 c5306Mm3;
        long downTime;
        1R2 r8 = (1R2) obj;
        csz.A0q(r8, 0);
        MotionEvent motionEventA00 = r8.A00();
        int actionMasked = motionEventA00.getActionMasked();
        boolean zValueOf = false;
        if (actionMasked != 0) {
            if (actionMasked == 3) {
                r0 = this.$hostTouchDownRef;
            }
            c5306Mm3 = this.$advanceTapGate;
            if (c5306Mm3 != null) {
                if (motionEventA00.getActionMasked() == 0) {
                    downTime = motionEventA00.getDownTime();
                    c5306Mm3.A05 = downTime;
                    if (c5306Mm3.A0G) {
                        c5306Mm3.A0E.A01 = Long.valueOf(downTime);
                    }
                }
                c5306Mm3.A0B = true;
                c5306Mm3.A03 = motionEventA00.getDownTime();
                c5306Mm3.A04 = motionEventA00.getEventTime();
                c5306Mm3.A02 = motionEventA00.getAction();
                c5306Mm3.A0D.onTouchEvent(motionEventA00);
            }
            return false;
        }
        float f = this.$prefetchCardSizePx - this.$frontCardInsetPx;
        boolean z = motionEventA00.getX() < this.$frontCardInsetPx || motionEventA00.getX() > f || motionEventA00.getY() < this.$frontCardInsetPx || motionEventA00.getY() > f;
        r0 = this.$hostTouchDownRef;
        zValueOf = Boolean.valueOf(z);
        r0.A03(zValueOf);
        this.$hostWhitespaceTapRef.A03(zValueOf);
        c5306Mm3 = this.$advanceTapGate;
        if (c5306Mm3 != null) {
            if (motionEventA00.getActionMasked() == 0) {
                downTime = motionEventA00.getDownTime();
                c5306Mm3.A05 = downTime;
                if (c5306Mm3.A0G) {
                    c5306Mm3.A0E.A01 = Long.valueOf(downTime);
                }
            }
            c5306Mm3.A0B = true;
            c5306Mm3.A03 = motionEventA00.getDownTime();
            c5306Mm3.A04 = motionEventA00.getEventTime();
            c5306Mm3.A02 = motionEventA00.getAction();
            c5306Mm3.A0D.onTouchEvent(motionEventA00);
        }
        return false;
    }
}
