package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.hatchkit.HatchKitFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L9u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1678L9u extends AnimatorListenerAdapter {
    public final int $t;
    public boolean A00;
    public final Object A01;
    public final Object A02;

    public C1678L9u(C1615L7i c1615L7i, Integer num, boolean z) {
        this.$t = 5;
        this.A02 = c1615L7i;
        this.A01 = num;
        this.A00 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
                this.A00 = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Function0 function0;
        switch (this.$t) {
            case 0:
                if (this.A00) {
                    return;
                }
                C6614NOl.A04((2Vu) this.A01, this.A02, 36);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                T6x t6x = (T6x) this.A02;
                if (t6x.A0D == this.A01) {
                    t6x.A0D = null;
                }
                if (this.A00) {
                    return;
                } else {
                    function0 = t6x.A0L;
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                T6x t6x2 = (T6x) this.A02;
                if (t6x2.A0D == this.A01) {
                    t6x2.A0D = null;
                }
                if (this.A00) {
                    return;
                }
                T6x.A06(t6x2);
                return;
            case 3:
                csz.A0n(animator);
                HatchKitFragment hatchKitFragment = (HatchKitFragment) this.A02;
                if (hatchKitFragment.A01 == animator) {
                    hatchKitFragment.A01 = null;
                }
                18l.A1V(!this.A00, (Function1) this.A01);
                return;
            case 4:
                if (this.A00) {
                    return;
                }
                ((View) this.A02).setVisibility(4);
                function0 = (Function0) this.A01;
                break;
            default:
                C1615L7i c1615L7i = (C1615L7i) this.A02;
                Integer num = (Integer) this.A01;
                c1615L7i.A0M = num;
                if (this.A00 || num == 0Rv.A0Y) {
                    C1615L7i.A05(c1615L7i);
                    return;
                }
                return;
        }
        function0.invoke();
    }

    public C1678L9u(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
    }
}
