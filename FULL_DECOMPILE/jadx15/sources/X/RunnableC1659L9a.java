package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import com.meta.foa.widgets.AnimatableView;

/* JADX INFO: renamed from: X.L9a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC1659L9a implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenLoadingViewHandler$showLoadingView$1";
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ L9E A01;

    public RunnableC1659L9a(FrameLayout frameLayout, L9E l9e) {
        this.A01 = l9e;
        this.A00 = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        L9E l9e = this.A01;
        FrameLayout frameLayout = this.A00;
        FrameLayout frameLayout2 = l9e.A00;
        if (frameLayout2 != null) {
            ViewParent parent = frameLayout2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(frameLayout2);
                frameLayout2.removeAllViews();
            }
        }
        boolean zDwQ = l9e.A04.DwQ();
        Interpolator interpolator = C1660L9b.A09;
        Context context = l9e.A01;
        C1660L9b c1660L9b = new C1660L9b(context, 1ez.A03(3IL.A0X, zDwQ), (int) T2h.A00(context, 1ez.A02(0Rv.A0e)));
        View animatableView = new AnimatableView(context);
        animatableView.A02(c1660L9b);
        FrameLayout frameLayout3 = l9e.A00;
        if (frameLayout3 == null) {
            frameLayout3 = new FrameLayout(context);
            l9e.A00 = frameLayout3;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        if (!l9e.A05) {
            C1661L9c c1661L9cA05 = 1ez.A05(0Rv.A0j);
            3IL r3 = (3IL) c1661L9cA05.A01;
            float f = c1661L9cA05.A00;
            GradientDrawable gradientDrawableA09 = Fv3.A09();
            gradientDrawableA09.setCornerRadius(T2h.A00(context, 1ez.A04(0Rv.A0Y)));
            gradientDrawableA09.setStroke((int) f, 1ez.A03(r3, zDwQ));
            gradientDrawableA09.setColor(1ez.A03(3IL.A0Y, zDwQ));
            2RE r10 = 1ez.A07(0Rv.A0P);
            Button button = new Button(context);
            button.setBackgroundDrawable(gradientDrawableA09);
            button.setText(2132017397);
            float f2 = r10.A00;
            button.setTextSize(f2);
            button.setLineSpacing(0.0f, AbstractC1603L6w.A01(context, button, r10, 3IL.A0e, zDwQ));
            QMT.A00();
            button.setTypeface(L9F.A00(context, ((6IX) r10.A04).name(), 0));
            AbstractC1603L6w.A0x(context, button, r10, f2);
            ViewOnClickListenerC5443Mpy.A00(button, l9e, 2);
            frameLayout3.addView(AbstractC1603L6w.A0C(context, button));
        }
        frameLayout3.addView(animatableView, layoutParams);
        frameLayout.addView(frameLayout3);
        animatableView.A00();
    }
}
