package X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.ui.emoji.model.BasicEmoji;

/* JADX INFO: renamed from: X.MRu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4494MRu {
    public static final void A00(View view, ViewGroup viewGroup, String str) {
        Context context = view.getContext();
        float fA00 = 18m.A00(context);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        viewGroup.getLocationOnScreen(iArr2);
        float fA02 = (iArr[0] - iArr2[0]) + (AbstractC1600L6t.A02(view) / 2.0f);
        float fA03 = (iArr[1] - iArr2[1]) + (AbstractC1600L6t.A03(view) / 2.0f);
        int i = (int) (20.0f * fA00);
        Drawable drawableBaM = Fv7.A0y().BaM(new BasicEmoji(str), i);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawableBaM);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        float f = i / 2.0f;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) (fA02 - f);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (fA03 - f);
        imageView.setLayoutParams(layoutParams);
        imageView.setClickable(false);
        imageView.setFocusable(false);
        imageView.setScaleX(0.2f);
        imageView.setScaleY(0.2f);
        imageView.setAlpha(1.0f);
        viewGroup.addView(imageView);
        float f2 = (-1KD.A01.A02()) * 44.0f * fA00;
        ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], 0.0f, (fA03 - (150.0f * fA00)) - fA03, 1);
        valueAnimatorA09.setDuration(2000L);
        L7F.A01(valueAnimatorA09, imageView, 23);
        ValueAnimator valueAnimatorA010 = AbstractC1601L6u.A09(new float[2], 0.0f, f2, 1);
        valueAnimatorA010.setDuration(1700L);
        L7F.A01(valueAnimatorA010, imageView, 22);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(1700L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        L7F.A01(valueAnimatorOfFloat, imageView, 18);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 30.0f, -30.0f);
        valueAnimatorOfFloat2.setDuration(1300L);
        L7F.A01(valueAnimatorOfFloat2, imageView, 19);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.2f, 1.0f);
        valueAnimatorOfFloat3.setDuration(200L);
        L7F.A01(valueAnimatorOfFloat3, imageView, 21);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.3f);
        valueAnimatorOfFloat4.setDuration(1500L);
        valueAnimatorOfFloat4.setInterpolator(new AccelerateInterpolator());
        L7F.A01(valueAnimatorOfFloat4, imageView, 20);
        AnimatorSet animatorSetA0I = AbstractC1602L6v.A0I(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorA09, valueAnimatorA010, valueAnimatorOfFloat, valueAnimatorOfFloat2, animatorSetA0I);
        animatorSet.addListener(new C1675L9r(imageView, viewGroup, 5));
        0Hq.A00(animatorSet);
    }
}
