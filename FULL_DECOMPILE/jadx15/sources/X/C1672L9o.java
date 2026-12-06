package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* JADX INFO: renamed from: X.L9o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1672L9o extends AnimatorListenerAdapter {
    public final /* synthetic */ int A00;
    public final /* synthetic */ LAI A01;
    public final /* synthetic */ AnimatorSet[] A02;

    public C1672L9o(LAI lai, AnimatorSet[] animatorSetArr, int i) {
        this.A02 = animatorSetArr;
        this.A00 = i;
        this.A01 = lai;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        AnimatorSet[] animatorSetArr = this.A02;
        int i = this.A00;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        animatorSetArr[i] = null;
        LAI lai = this.A01;
        if (i >= 0) {
            lai.A00[i] = null;
        }
        lai.invalidateSelf();
    }
}
