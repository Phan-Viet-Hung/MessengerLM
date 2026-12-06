package X;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: X.L8d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1636L8d extends LinearLayout {
    public AnimatorSet A00;
    public C1637L8e A01;

    public static final View A00(C1636L8d c1636L8d, int i) {
        View viewFindViewById = c1636L8d.findViewById(i);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw 001.A0Q(0SF.A0V("findViewById:", i));
    }

    public static final void A01(View view, int i) {
        Drawable background = view.getBackground();
        if (background instanceof ShapeDrawable) {
            AbstractC1600L6t.A1M((ShapeDrawable) background, i);
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        AnimatorSet animatorSet;
        int iA06 = 05s.A06(-327638327);
        super.onAttachedToWindow();
        AnimatorSet animatorSet2 = this.A00;
        if ((animatorSet2 == null || !animatorSet2.isStarted()) && (animatorSet = this.A00) != null) {
            0Hq.A00(animatorSet);
        }
        05s.A0C(-1882049637, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(1586378804);
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.A00;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.A00 = null;
        05s.A0C(1359596737, iA06);
    }
}
