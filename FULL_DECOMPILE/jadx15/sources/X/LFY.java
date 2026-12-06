package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.attachreceipt.models.ConfirmButtonComponent;
import com.facebook.payments.ui.ctabutton.DualTextCtaButtonView;
import com.facebook.payments.ui.ctabutton.PaymentCtaButtonView;
import com.facebook.payments.ui.ctabutton.SingleTextCtaButtonView;
import com.facebook.widget.text.BetterTextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFY extends 38y implements View.OnClickListener {
    public static final String __redex_internal_original_name = "AttachReceiptConfirmFragment";
    public Uri A00;
    public View A01;
    public ConstraintLayout A02;
    public FbUserSession A03;
    public InterfaceC6660NQf A04;
    public ConfirmButtonComponent A05;
    public boolean A06;
    public String A07;
    public final 19I A0A = 19H.A00(4);
    public final 19I A08 = Fv4.A0J();
    public final 19I A09 = 19H.A00(196855);

    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, com.facebook.payments.ui.ctabutton.PaymentCtaButtonView] */
    public static final void A01(LFY lfy) {
        CharSequence transformation;
        boolean z;
        View view = lfy.A01;
        if (view == null || lfy.A05 == null) {
            return;
        }
        ?? r6 = (PaymentCtaButtonView) view.requireViewById(2131428507);
        r6.A08();
        ConfirmButtonComponent confirmButtonComponent = lfy.A05;
        csz.A0p(confirmButtonComponent);
        String str = confirmButtonComponent.A01;
        ConfirmButtonComponent confirmButtonComponent2 = lfy.A05;
        csz.A0p(confirmButtonComponent2);
        String str2 = confirmButtonComponent2.A00;
        if (str == null || str2 != null) {
            r6.A01 = r6.A00;
            r6.A02.setVisibility(8);
            r6.A00.setVisibility(0);
            DualTextCtaButtonView dualTextCtaButtonView = r6.A00;
            boolean z2 = dualTextCtaButtonView.A03;
            BetterTextView betterTextView = dualTextCtaButtonView.A01;
            if (z2) {
                CharSequence transformation2 = null;
                if (str == null) {
                    transformation = null;
                } else {
                    AjO ajO = dualTextCtaButtonView.A00;
                    ajO.getClass();
                    transformation = ajO.getTransformation(str, dualTextCtaButtonView.A01);
                }
                betterTextView.setText(transformation);
                BetterTextView betterTextView2 = dualTextCtaButtonView.A02;
                if (str2 != null) {
                    AjO ajO2 = dualTextCtaButtonView.A00;
                    ajO2.getClass();
                    transformation2 = ajO2.getTransformation(str2, dualTextCtaButtonView.A02);
                }
                betterTextView2.setText(transformation2);
            } else {
                betterTextView.setText(str);
                dualTextCtaButtonView.A02.setText(str2);
            }
        } else {
            SingleTextCtaButtonView singleTextCtaButtonView = r6.A02;
            r6.A01 = singleTextCtaButtonView;
            singleTextCtaButtonView.setVisibility(0);
            r6.A00.setVisibility(8);
            r6.A02.A08(str);
        }
        r6.setOnClickListener(lfy);
        if (lfy.A06) {
            r6.A08();
            z = true;
        } else {
            Drawable drawable = r6.getContext().getDrawable(2132542672);
            if (drawable != null) {
                r6.setBackground(drawable);
            }
            View view2 = (View) r6.A01;
            Drawable drawable2 = view2.getContext().getDrawable(2132542672);
            if (drawable2 != null) {
                view2.setBackground(drawable2);
            }
            z = false;
        }
        r6.setEnabled(z);
    }

    public void A1Y(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        csz.A0q(layoutInflater, 0);
        super.A1Y(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            this.A01 = view;
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            this.A02 = view.requireViewById(2131428508);
            View view2 = this.A01;
            csz.A0p(view2);
            18n.A0s(view2, migColorSchemeA0H);
            A01(this);
            View view3 = this.A01;
            if (view3 == null || this.A05 == null) {
                return;
            }
            TextView textViewA0D = Dhk.A0D(view3, 2131428319);
            textViewA0D.setTextColor(ANS.A0W(this.A08).Cyd());
            String strA0i = 18l.A0i(7Bs.A0A(this), 2132020104);
            String strA0i2 = 18l.A0i(7Bs.A0A(this), 2132022161);
            SpannableString spannableStringA0I = AbstractC1600L6t.A0I(strA0i);
            C1706LAw c1706LAw = new C1706LAw(this, 1);
            int iA0V = QJX.A0V(strA0i, strA0i2, 0, false);
            spannableStringA0I.setSpan(c1706LAw, iA0V, strA0i2.length() + iA0V, 33);
            textViewA0D.setText(spannableStringA0I);
            textViewA0D.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        csz.A0n(context);
        super.onAttach(context);
        this.A03 = Fv8.A0E(this);
        this.A04 = (InterfaceC6660NQf) context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws 0S4 {
        String str;
        int iA05 = 05s.A05(-1980060918);
        if (this.A00 != null && (str = this.A07) != null && str.length() != 0) {
            190.A03(131379);
            if (this.A03 == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            requireContext();
            csz.A0p(this.A00);
            csz.A0p(this.A07);
            Rnr rnr = (Rnr) 19I.A0F(this.A09);
            if (this.A03 == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            rnr.A03(MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "image_upload_failed");
            if (this.A02 != null) {
                this.A06 = false;
                A01(this);
            }
        }
        05s.A0B(-411772130, iA05);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1733834150);
        csz.A0q(layoutInflater, 0);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            this.A07 = bundle2.getString("invoice_id");
            Bundle bundle3 = ((Fragment) this).mArguments;
            csz.A0p(bundle3);
            this.A05 = (ConfirmButtonComponent) bundle3.getParcelable("confirm_button_param_key");
        }
        View viewInflate = layoutInflater.inflate(2132803697, viewGroup, false);
        05s.A08(688195478, iA02);
        return viewInflate;
    }
}
