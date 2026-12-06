package X;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ml2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5275Ml2 {
    public static final ImmutableList A00;
    public static final ImmutableList A01;
    public static final ImmutableList A02;
    public static final ImmutableList A03;
    public static final TimeInterpolator A04;
    public static final TimeInterpolator A05;

    static {
        PathInterpolator pathInterpolator = new PathInterpolator(0.85f, 0.0f, 0.85f, 0.9f);
        A04 = pathInterpolator;
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.1f, 0.0f, 0.0f, 1.0f);
        A05 = pathInterpolator2;
        A01 = ImmutableList.of(new C2473Lch(pathInterpolator2, -2.0f, 20T.A02(375.0d)), A02(new LinearInterpolator(), 100.0d, -2.0f), new C2473Lch(pathInterpolator, 0.2f, 20T.A02(310.0d)), A02(new AccelerateDecelerateInterpolator(), 215.0d, 0.0f));
        A00 = ImmutableList.of(A02(pathInterpolator2, 375.0d, 2.0f), new C2473Lch(new AccelerateDecelerateInterpolator(), 2.4f, 20T.A02(100.0d)), new C2473Lch(new AccelerateDecelerateInterpolator(), 0.85f, 20T.A02(310.0d)), A02(new AccelerateDecelerateInterpolator(), 215.0d, 1.0f));
        A02 = ImmutableList.of(A02(pathInterpolator2, 375.0d, 1.0f), A02(new LinearInterpolator(), 100.0d, 1.0f), A02(pathInterpolator, 310.0d, 0.0f));
        A03 = ImmutableList.of(A02(pathInterpolator2, 375.0d, 1.0f), A02(new LinearInterpolator(), 100.0d, 1.0f), A02(pathInterpolator, 310.0d, 0.0f));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final AnimatorSet A00(List list, Function1 function1) throws 0S4 {
        ArrayList arrayListA02 = 39B.A02(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C2473Lch c2473Lch = (C2473Lch) obj;
            arrayListA02.add(A01(c2473Lch.A02, function1, i == 0 ? 0.0f : ((C2473Lch) list.get(i - 1)).A00, c2473Lch.A00, c2473Lch.A01));
            i = i2;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayListA02);
        return animatorSet;
    }

    public static final ValueAnimator A01(TimeInterpolator timeInterpolator, Function1 function1, float f, float f2, long j) {
        YTm yTm = new YTm(function1, f2, f, 1);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        L7F.A01(valueAnimatorOfFloat, yTm, 43);
        return valueAnimatorOfFloat;
    }

    public static C2473Lch A02(TimeInterpolator timeInterpolator, double d, float f) {
        return new C2473Lch(timeInterpolator, f, 20T.A02(d));
    }
}
