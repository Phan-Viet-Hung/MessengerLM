package X;

import android.animation.Animator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mmt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5349Mmt implements Animator.AnimatorListener {
    public final /* synthetic */ 1PX A00;
    public final /* synthetic */ 1PX A01;
    public final /* synthetic */ 1PX A02;
    public final /* synthetic */ Function0 A03;
    public final /* synthetic */ 1xf A04;

    public C5349Mmt(1PX r1, 1PX r2, 1PX r3, Function0 function0, 1xf r5) {
        this.A04 = r5;
        this.A02 = r1;
        this.A00 = r2;
        this.A01 = r3;
        this.A03 = function0;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.A04.element) {
            return;
        }
        1PX r0 = this.A02;
        Float fA0d = 7Bs.A0d();
        r0.A00(fA0d);
        this.A00.A00(fA0d);
        1PX r1 = this.A01;
        if (r1 != null) {
            Fv4.A1G(r1, 0.0f);
        }
        this.A03.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
