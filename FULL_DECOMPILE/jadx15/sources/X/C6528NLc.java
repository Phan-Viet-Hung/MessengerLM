package X;

import android.os.Handler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6528NLc extends Vuw implements Function0 {
    public final /* synthetic */ 1Pz $expiryMonthYearInputHandle;
    public final /* synthetic */ boolean $hasEnteredIncorrectPan;
    public final /* synthetic */ boolean $hasEnteredValidCvv;
    public final /* synthetic */ 2Vu $hasEnteredValidExpiryMonthYear;
    public final /* synthetic */ boolean $isSelectedCardExpired;
    public final /* synthetic */ boolean $isSelectedCardUnbound;
    public final /* synthetic */ 1Pz $panTextInputHandle;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3187Lp1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6528NLc(C3187Lp1 c3187Lp1, 2Gk r3, 1Pz r4, 1Pz r5, 2Vu r6, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$isSelectedCardUnbound = z;
        this.$hasEnteredIncorrectPan = z2;
        this.$isSelectedCardExpired = z3;
        this.$hasEnteredValidExpiryMonthYear = r6;
        this.$hasEnteredValidCvv = z4;
        this.this$0 = c3187Lp1;
        this.$this_render = r3;
        this.$panTextInputHandle = r4;
        this.$expiryMonthYearInputHandle = r5;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Handler handlerA07;
        Runnable runnableC6285N9m;
        if (!this.$isSelectedCardUnbound || !this.$hasEnteredIncorrectPan) {
            if (this.$isSelectedCardExpired && !4HX.A1X(this.$hasEnteredValidExpiryMonthYear)) {
                handlerA07 = 001.A07();
                runnableC6285N9m = new RunnableC6285N9m(this.$this_render, this.$expiryMonthYearInputHandle);
            } else if (this.$hasEnteredValidCvv) {
                this.this$0.A0C.invoke();
            }
            return Unit.INSTANCE;
        }
        handlerA07 = 001.A07();
        runnableC6285N9m = new RunnableC6284N9l(this.$this_render, this.$panTextInputHandle);
        handlerA07.post(runnableC6285N9m);
        return Unit.INSTANCE;
    }
}
