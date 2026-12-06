package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.meta.foa.widgets.AnimatableView;

/* JADX INFO: renamed from: X.NAx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6322NAx implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenNativeLoadingViewHandler$showLoadingView$1";
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ ML1 A01;
    public final /* synthetic */ boolean A02;

    public RunnableC6322NAx(FrameLayout frameLayout, ML1 ml1, boolean z) {
        this.A01 = ml1;
        this.A00 = frameLayout;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ML1 ml1 = this.A01;
        FrameLayout frameLayout = this.A00;
        boolean z = this.A02;
        Context context = ml1.A00;
        csz.A0n(context);
        boolean zA00 = 1bu.A00();
        Interpolator interpolator = C1660L9b.A09;
        C1660L9b c1660L9b = new C1660L9b(context, 1ez.A03(3IL.A0X, zA00), (int) T2h.A00(context, 1ez.A02(0Rv.A0e)));
        View animatableView = new AnimatableView(context);
        animatableView.A02(c1660L9b);
        FrameLayout frameLayout2 = ml1.A02;
        if (frameLayout2 == null) {
            frameLayout2 = new FrameLayout(context);
            ml1.A02 = frameLayout2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        C1661L9c c1661L9cA05 = 1ez.A05(0Rv.A0j);
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        Context context2 = ml1.A00;
        gradientDrawableA09.setCornerRadius(T2h.A00(context2, 1ez.A04(0Rv.A0Y)));
        gradientDrawableA09.setStroke((int) c1661L9cA05.A00, 1ez.A03((3IL) c1661L9cA05.A01, zA00));
        gradientDrawableA09.setColor(1ez.A03(3IL.A0Y, zA00));
        2RE r11 = 1ez.A07(0Rv.A0P);
        Button button = new Button(context2);
        button.setBackgroundDrawable(gradientDrawableA09);
        button.setText(2132022445);
        float f = r11.A00;
        button.setTextSize(f);
        button.setLineSpacing(0.0f, AbstractC1603L6w.A01(context2, button, r11, 3IL.A0e, zA00));
        AbstractC1603L6w.A0x(context2, button, r11, f);
        button.setOnClickListener(new KAO(0, ml1, z));
        LinearLayout linearLayoutA0C = AbstractC1603L6w.A0C(context, button);
        frameLayout2.addView(animatableView, layoutParams);
        frameLayout2.addView(linearLayoutA0C);
        ViewGroup viewGroup = (ViewGroup) frameLayout2.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(frameLayout2);
        }
        frameLayout.addView(frameLayout2);
        animatableView.A00();
    }
}
