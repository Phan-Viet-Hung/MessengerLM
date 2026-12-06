package X;

import android.animation.TimeAnimator;

/* JADX INFO: renamed from: X.Mmu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5350Mmu implements TimeAnimator.TimeListener {
    public final /* synthetic */ C3341LrV A00;
    public final /* synthetic */ 1PX A01;

    public C5350Mmu(C3341LrV c3341LrV, 1PX r2) {
        this.A01 = r2;
        this.A00 = c3341LrV;
    }

    @Override // android.animation.TimeAnimator.TimeListener
    public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
        this.A01.A00(Long.valueOf(this.A00.A02.A00()));
    }
}
