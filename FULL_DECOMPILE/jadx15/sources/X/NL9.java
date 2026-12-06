package X;

import android.os.Handler;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL9 extends Vuw implements Function0 {
    public final /* synthetic */ 2np $growAnimator;
    public final /* synthetic */ 2np $growAnimatorRunnable;
    public final /* synthetic */ 2np $springAnimation;
    public final /* synthetic */ 2np $startAnimatorRunnable;
    public final /* synthetic */ Handler $uiHandler;
    public final /* synthetic */ 87H this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL9(Handler handler, 2np r3, 2np r4, 2np r5, 2np r6, 87H r7) {
        super(0);
        this.this$0 = r7;
        this.$uiHandler = handler;
        this.$startAnimatorRunnable = r3;
        this.$growAnimatorRunnable = r4;
        this.$growAnimator = r5;
        this.$springAnimation = r6;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        87H r8 = this.this$0;
        87K r2 = new 87K(this.$uiHandler, this.$startAnimatorRunnable, this.$growAnimatorRunnable, this.$growAnimator, this.$springAnimation, r8);
        2Ev r0 = r8.A04;
        if (r0 != null) {
            r0.A02.add(r2);
        }
        return C1664L9f.A00(r2, this.this$0, 23);
    }
}
