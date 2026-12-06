package X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import com.facebook.fbui.widget.glyph.GlyphButton;

/* JADX INFO: renamed from: X.L9v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogC1679L9v extends Dialog {
    public View A00;

    private final void A00() {
        001.A07().postDelayed(new RunnableC6243N7w(this), 250L);
        View view = this.A00;
        if (view != null) {
            view.animate().setInterpolator(7YF.A03.value).translationY(AbstractC1600L6t.A03(view)).setDuration(200L);
        }
    }

    public final void A02(Context context, View view, String str, boolean z, boolean z2) {
        View view2 = this.A00;
        if (view2 != null) {
            View viewRequireViewById = view2.requireViewById(2131427451);
            viewRequireViewById.setImportantForAccessibility(2);
            viewRequireViewById.setContentDescription(getContext().getString(2132017152));
            viewRequireViewById.setVisibility(z ? 8 : 0);
            TextView textViewA0D = Dhk.A0D(view2, 2131427453);
            textViewA0D.setFocusable(true);
            textViewA0D.setAccessibilityHeading(true);
            if (z2) {
                view2.requireViewById(2131427449).setVisibility(8);
                textViewA0D.setVisibility(8);
            } else {
                textViewA0D.setText(str);
                View viewRequireViewById2 = view2.requireViewById(2131427452);
                viewRequireViewById2.setFocusable(true);
                viewRequireViewById2.setContentDescription(textViewA0D.getText());
            }
            View view3 = this.A00;
            if (view3 != null) {
                view3.setBackgroundTintList(ColorStateList.valueOf(Fv3.A01(context, 1js.A0K)));
                GlyphButton glyphButtonRequireViewById = view3.requireViewById(2131427451);
                csz.A0n(context);
                glyphButtonRequireViewById.A01(new 1k7(context, (SparseIntArray) null).A04(1js.A01));
                View viewRequireViewById3 = view3.requireViewById(2131427450);
                csz.A0n(context);
                Dhh.A14(viewRequireViewById3, new 1k7(context, (SparseIntArray) null).A04(z2 ? 1js.A0L : 1js.A1y));
                if (!z2) {
                    TextView textViewA0D2 = Dhk.A0D(view3, 2131427453);
                    csz.A0n(context);
                    textViewA0D2.setTextColor(new 1k7(context, (SparseIntArray) null).A04(1js.A1h));
                    View viewRequireViewById4 = view3.requireViewById(2131427449);
                    csz.A0n(context);
                    Dhh.A14(viewRequireViewById4, new 1k7(context, (SparseIntArray) null).A04(1js.A0l));
                }
            }
            ((ViewGroup) view2.requireViewById(2131427454)).addView(view);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        A00();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        A00();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        this.A00 = findViewById(2131427454);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        View view = this.A00;
        if (view != null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            translateAnimation.setInterpolator(7YF.A02.value);
            translateAnimation.setDuration(280L);
            view.startAnimation(translateAnimation);
        }
    }
}
