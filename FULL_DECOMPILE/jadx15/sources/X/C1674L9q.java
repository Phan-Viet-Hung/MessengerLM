package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: X.L9q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1674L9q extends AnimatorListenerAdapter {
    public boolean A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ java.util.Map A02;

    public C1674L9q(java.util.Map map, String str) {
        this.A02 = map;
        this.A01 = str;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.A00 = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        csz.A0n(animator);
        if (this.A00) {
            return;
        }
        java.util.Map map = this.A02;
        String str = this.A01;
        if (map.get(str) == animator) {
            map.remove(str);
        }
    }
}
