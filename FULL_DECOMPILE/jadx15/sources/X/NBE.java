package X;

import android.animation.Animator;
import android.animation.TimeAnimator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBE implements Runnable {
    public static final String __redex_internal_original_name = "RotatingReactionEmojiComponent$render$2$2";
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ GMK A02;

    public NBE(2np r1, 2Vu r2, GMK gmk) {
        this.A00 = r1;
        this.A02 = gmk;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            2np r4 = this.A00;
            if (Fv3.A0u(r4) == null) {
                1PX r3 = (1PX) this.A01.getValue();
                TimeAnimator timeAnimator = new TimeAnimator();
                timeAnimator.setTimeListener(new C5351Mmv(r3, 0));
                r4.A03(timeAnimator);
            }
            Animator animatorA07 = AbstractC1601L6u.A07(r4);
            if (animatorA07 == null || animatorA07.isStarted()) {
                return;
            }
            0Hq.A00(animatorA07);
        } catch (Exception unused) {
        }
    }
}
