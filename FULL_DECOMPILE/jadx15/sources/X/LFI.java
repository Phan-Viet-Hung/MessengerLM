package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.text.BetterTextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFI extends 38y {
    public static final String __redex_internal_original_name = "AttachReceiptTitleFragment";
    public LithoView A00;
    public MigColorScheme A01;
    public InterfaceC6660NQf A02;
    public BetterTextView A03;
    public BetterTextView A04;
    public BetterTextView A05;
    public final 19I A06 = Fv4.A0J();

    public void A1Y(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        csz.A0n(layoutInflater);
        super.A1Y(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            BetterTextView betterTextViewFindViewById = view.findViewById(2131428229);
            this.A03 = betterTextViewFindViewById;
            if (betterTextViewFindViewById != null) {
                betterTextViewFindViewById.setTextColor(ANS.A0W(this.A06).C4J());
                BetterTextView betterTextView = this.A03;
                csz.A0p(betterTextView);
                ViewOnClickListenerC5443Mpy.A00(betterTextView, this, 22);
            }
            LithoView lithoViewFindViewById = view.findViewById(2131429151);
            this.A00 = lithoViewFindViewById;
            if (lithoViewFindViewById != null) {
                Drawable drawableA00 = InterfaceC6752NTz.A00(Dhg.A08(requireActivity()), AbstractC1602L6v.A0S(), ady.A0k);
                LithoView lithoView = this.A00;
                csz.A0p(lithoView);
                LithoView lithoView2 = this.A00;
                csz.A0p(lithoView2);
                2KG r1 = AbstractC1601L6u.A0I(drawableA00, lithoView2.A0B);
                r1.A23(-14582545);
                r1.A0B();
                lithoView.A12(r1.A00);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        csz.A0n(context);
        super.onAttach(context);
        this.A02 = (InterfaceC6660NQf) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1311316261);
        csz.A0q(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(2132803701, viewGroup, false);
        MigColorScheme migColorSchemeA0H = this.A01;
        if (migColorSchemeA0H == null) {
            migColorSchemeA0H = 18m.A0H();
            this.A01 = migColorSchemeA0H;
        }
        csz.A0p(migColorSchemeA0H);
        18n.A0s(viewInflate, migColorSchemeA0H);
        BetterTextView betterTextViewFindViewById = viewInflate.findViewById(2131432294);
        this.A05 = betterTextViewFindViewById;
        if (betterTextViewFindViewById != null) {
            MigColorScheme migColorSchemeA0H2 = this.A01;
            if (migColorSchemeA0H2 == null) {
                migColorSchemeA0H2 = 18m.A0H();
                this.A01 = migColorSchemeA0H2;
            }
            csz.A0p(migColorSchemeA0H2);
            AbstractC1601L6u.A1L(betterTextViewFindViewById, migColorSchemeA0H2);
        }
        BetterTextView betterTextViewFindViewById2 = viewInflate.findViewById(2131432021);
        this.A04 = betterTextViewFindViewById2;
        if (betterTextViewFindViewById2 != null) {
            MigColorScheme migColorSchemeA0H3 = this.A01;
            if (migColorSchemeA0H3 == null) {
                migColorSchemeA0H3 = 18m.A0H();
                this.A01 = migColorSchemeA0H3;
            }
            csz.A0p(migColorSchemeA0H3);
            betterTextViewFindViewById2.setTextColor(migColorSchemeA0H3.Cyd());
        }
        View viewFindViewById = viewInflate.findViewById(2131431647);
        if (viewFindViewById != null) {
            MigColorScheme migColorSchemeA0H4 = this.A01;
            if (migColorSchemeA0H4 == null) {
                migColorSchemeA0H4 = 18m.A0H();
                this.A01 = migColorSchemeA0H4;
            }
            csz.A0p(migColorSchemeA0H4);
            Dhh.A14(viewFindViewById, migColorSchemeA0H4.C41());
        }
        05s.A08(-191811968, iA02);
        return viewInflate;
    }
}
