package X;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MjW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5194MjW {
    public static final Interpolator A00 = new PathInterpolator(0.17f, 0.17f, 0.0f, 1.0f);

    public static final ValueAnimator A00(1PX r9, 1PX r10, 1PX r11, Function0 function0, Function0 function1) {
        function0.invoke();
        Fv4.A1G(r9, 0.5813953f);
        Fv4.A1G(r10, 0.0f);
        float fA05 = r11 != null ? AbstractC1602L6v.A05(r11) : 1.0f;
        1xf r12 = new 1xf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new RsY(r9, r10, r11, fA05, 3));
        valueAnimatorOfFloat.addListener(new L8Z(r12, 8));
        valueAnimatorOfFloat.addListener(new C5349Mmt(r9, r10, r11, function1, r12));
        0Hq.A00(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public static final boolean A01(2np r4, 2np r5, 2np r6, 2np r7, 2np r8, String str, List list, List list2, int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        List list3 = (List) Fv3.A0u(r4);
        if (list3 != null) {
            z3 = csz.areEqual(QJb.A0y(list3), QJb.A0y(list)) ? false : true;
        }
        if (i == AbstractC1602L6v.A0C(r5) && csz.areEqual(list2, Fv3.A0u(r6))) {
            z4 = csz.areEqual(str, Fv3.A0u(r7)) ? false : true;
        }
        return z && z2 && (!Fv7.A1a(r8) || (z3 && !z4));
    }
}
