package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBN implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenErrorViewHandler$showErrorView$1";
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ L9D A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public NBN(FrameLayout frameLayout, L9D l9d, boolean z, boolean z2) {
        this.A01 = l9d;
        this.A00 = frameLayout;
        this.A02 = z;
        this.A03 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        ViewParent parent;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        L9D l9d = this.A01;
        FrameLayout frameLayout4 = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        FrameLayout frameLayout5 = l9d.A00;
        if (frameLayout5 == null) {
            l9d.A00 = new FrameLayout(l9d.A01);
        } else if (frameLayout5.getParent() != null && (frameLayout = l9d.A00) != null) {
            ViewParent parent2 = frameLayout.getParent();
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(frameLayout);
            }
            frameLayout.removeAllViews();
        }
        boolean zDwQ = l9d.A05.DwQ();
        float fA01 = 1ez.A01(MGQ.A08);
        Context context = l9d.A01;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        Context contextA08 = 18l.A08(linearLayout);
        linearLayout.setPadding((int) T2h.A00(contextA08, fA01), 0, (int) T2h.A00(contextA08, fA01), 0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        Context context2 = imageView.getContext();
        imageView.setImageDrawable(4Zc.A02((Resources.Theme) null, context2.getResources(), 2132542937));
        imageView.setPadding(0, 0, 0, (int) T2h.A00(context2, 1ez.A01(MGQ.A0B)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        imageView.setLayoutParams(layoutParams);
        linearLayout.addView(imageView);
        2RE r15 = 1ez.A07(0Rv.A05);
        TextView textView = new TextView(context);
        textView.setText(2132017340);
        textView.setGravity(17);
        textView.setMaxLines(3);
        3IL r6 = 3IL.A0W;
        textView.setTextColor(1ez.A03(r6, zDwQ));
        float f = r15.A00;
        textView.setTextSize(f);
        textView.setLineSpacing(0.0f, 1ez.A00(r15.A02));
        Context contextA09 = 18l.A08(textView);
        AbstractC1603L6w.A0x(contextA09, textView, r15, f);
        QMT.A00();
        String str = ((6IX) r15.A04).value;
        csz.A0q(str, 1);
        textView.setTypeface(L9F.A00(contextA09, str, 1));
        textView.setPadding(0, 0, 0, (int) T2h.A00(contextA09, 1ez.A01(MGQ.A0A)));
        AbstractC1601L6u.A1I(textView, -1, -2);
        linearLayout.addView(textView);
        2RE r14 = 1ez.A07(0Rv.A00);
        TextView textView2 = new TextView(context);
        textView2.setText(2132017338);
        textView2.setGravity(17);
        textView2.setMaxLines(7);
        textView2.setTextColor(1ez.A03(r6, zDwQ));
        float f2 = r14.A00;
        textView2.setTextSize(f2);
        textView2.setLineSpacing(0.0f, 1ez.A00(r14.A02));
        Context contextA010 = 18l.A08(textView2);
        AbstractC1603L6w.A0x(contextA010, textView2, r14, f2);
        QMT.A00();
        String str2 = ((6IX) r14.A04).value;
        csz.A0q(str2, 1);
        textView2.setTypeface(L9F.A00(contextA010, str2, 0));
        AbstractC1601L6u.A1I(textView2, -1, -2);
        linearLayout.addView(textView2);
        if (z && (frameLayout3 = l9d.A00) != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2132476050);
            imageView2.setColorFilter(1ez.A03(3IL.A0T, zDwQ));
            ViewOnClickListenerC5443Mpy.A00(imageView2, l9d, 0);
            imageView2.setContentDescription(context.getString(R.string.cancel));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) T2h.A00(context, 24.0f), (int) T2h.A00(context, 24.0f));
            layoutParams2.setMargins((int) T2h.A00(context, 20.0f), (int) T2h.A00(context, 30.0f), 0, 0);
            layoutParams2.gravity = 51;
            frameLayout3.addView(imageView2, layoutParams2);
        }
        FrameLayout frameLayout6 = l9d.A00;
        if (frameLayout6 != null) {
            frameLayout6.addView(linearLayout);
        }
        if (z2 && (frameLayout2 = l9d.A00) != null) {
            C1661L9c c1661L9cA05 = 1ez.A05(0Rv.A01);
            GradientDrawable gradientDrawableA09 = Fv3.A09();
            gradientDrawableA09.setCornerRadius(T2h.A00(context, 1ez.A04(0Rv.A0Y)));
            gradientDrawableA09.setColor(1ez.A03(3IL.A0Q, zDwQ));
            gradientDrawableA09.setStroke((int) c1661L9cA05.A00, 1ez.A03((3IL) c1661L9cA05.A01, zDwQ));
            2RE r7 = 1ez.A07(0Rv.A0P);
            Button button = new Button(context);
            button.setBackground(gradientDrawableA09);
            button.setText(2132017339);
            float f3 = r7.A00;
            button.setTextSize(f3);
            button.setLineSpacing(0.0f, AbstractC1603L6w.A01(context, button, r7, 3IL.A0S, zDwQ));
            QMT.A00();
            button.setTypeface(L9F.A00(context, ((6IX) r7.A04).name(), 0));
            AbstractC1603L6w.A0x(context, button, r7, f3);
            int iA01 = (int) 1ez.A01(MGQ.A05);
            button.setPadding(iA01, 0, iA01, 0);
            ViewOnClickListenerC5443Mpy.A00(button, l9d, 1);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setGravity(80);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.setMargins((int) T2h.A00(context, 20.0f), 0, (int) T2h.A00(context, 20.0f), (int) T2h.A00(context, 20.0f));
            layoutParams3.weight = 1.0f;
            linearLayout2.addView(button, layoutParams3);
            frameLayout2.addView(linearLayout2);
        }
        FrameLayout frameLayout7 = l9d.A00;
        if (frameLayout7 != null && (parent = frameLayout7.getParent()) != null) {
            ((ViewGroup) parent).removeView(l9d.A00);
        }
        frameLayout4.addView(l9d.A00);
    }
}
