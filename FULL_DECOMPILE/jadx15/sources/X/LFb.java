package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.payments.p2m.attachreceipt.models.PhotoUploadComponent;
import com.facebook.ui.compat.fbrelativelayout.FbRelativeLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFb extends 38y implements CallerContextable {
    public static final 2Qp A08;
    public LithoView A00;
    public InterfaceC6660NQf A01;
    public PhotoUploadComponent A02;
    public FbRelativeLayout A03;
    public FbRelativeLayout A04;
    public static final String __redex_internal_original_name = "AttachReceiptUploadPhotoFragment";
    public static final CallerContext A07 = CallerContext.A0A(__redex_internal_original_name);
    public final 19I A06 = 19H.A00(229458);
    public final 19I A05 = Fv4.A0J();

    static {
        2Qr r1 = new 2Qr(2Qp.A0i);
        r1.A0c = true;
        Fv3.A1M(r1, 8.0f);
        A08 = AbstractC1601L6u.A0L(2Qt.A05, r1);
    }

    public static final void A01(LFb lFb, boolean z) {
        FbRelativeLayout fbRelativeLayout = lFb.A04;
        if (fbRelativeLayout != null) {
            fbRelativeLayout.setVisibility(z ? 0 : 8);
        }
        FbRelativeLayout fbRelativeLayout2 = lFb.A03;
        if (fbRelativeLayout2 != null) {
            fbRelativeLayout2.setVisibility(z ? 8 : 0);
        }
    }

    public void A1Y(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        csz.A0q(layoutInflater, 0);
        super.A1Y(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            View viewRequireViewById = view.requireViewById(2131431030);
            this.A04 = view.requireViewById(2131431033);
            this.A00 = view.requireViewById(2131429736);
            this.A03 = view.requireViewById(2131429737);
            if (this.A02 != null) {
                TextView textViewA0D = Dhk.A0D(view, 2131432465);
                AbstractC1601L6u.A1L(textViewA0D, ANS.A0W(this.A05));
                PhotoUploadComponent photoUploadComponent = this.A02;
                csz.A0p(photoUploadComponent);
                textViewA0D.setText(photoUploadComponent.A01);
            }
            if (this.A02 != null) {
                TextView textViewA0D2 = Dhk.A0D(view, 2131432464);
                textViewA0D2.setTextColor(ANS.A0W(this.A05).Cyd());
                PhotoUploadComponent photoUploadComponent2 = this.A02;
                csz.A0p(photoUploadComponent2);
                textViewA0D2.setText(photoUploadComponent2.A00);
            }
            if (getContext() != null) {
                View viewRequireViewById2 = view.requireViewById(2131428796);
                LithoView lithoViewRequireViewById = view.requireViewById(2131428798);
                InterfaceC6752NTz interfaceC6752NTzA0S = AbstractC1602L6v.A0S();
                Context context = getContext();
                csz.A0p(context);
                2KG r1 = AbstractC1601L6u.A0I(InterfaceC6752NTz.A00(context, interfaceC6752NTzA0S, ady.ALe), lithoViewRequireViewById.A0B);
                r1.A24(1js.A1g.lightModeFallBackColorRes);
                r1.A0B();
                lithoViewRequireViewById.A11(r1.A00);
                ViewOnClickListenerC5443Mpy.A00(viewRequireViewById2, this, 23);
            }
            FbRelativeLayout fbRelativeLayout = this.A04;
            if (fbRelativeLayout != null) {
                0MK r8 = this.A05.A00;
                Dhh.A14(fbRelativeLayout, HqA.A0V(r8).BX5());
                Drawable drawableA00 = InterfaceC6752NTz.A00(18l.A08(view), (InterfaceC6752NTz) 19I.A0F(this.A06), ady.AGE);
                LithoView lithoViewFindViewById = view.findViewById(2131429732);
                if (lithoViewFindViewById != null) {
                    20X r5 = 1Rt.A02;
                    ArrayList arrayListA0z = 001.A0z();
                    1PS r2 = lithoViewFindViewById.A0B;
                    2KG r3 = AbstractC1601L6u.A0I(drawableA00, r2);
                    r3.A24(1js.A1J.lightModeFallBackColorRes);
                    r3.A0n(5.0f);
                    Fv7.A1H(r3, arrayListA0z);
                    2Qm r4 = 2Qk.A04(r2, 0);
                    r4.A2S(HqA.A0V(r8));
                    r4.A2K(2132018194);
                    r4.A2D();
                    r4.A2Q(2QF.A0A);
                    7Bt.A1M(r4, arrayListA0z);
                    lithoViewFindViewById.A12(Fv5.A0d(r5, arrayListA0z, false));
                }
            }
            ViewOnClickListenerC5443Mpy.A00(viewRequireViewById, this, 24);
            A01(this, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        csz.A0n(context);
        super.onAttach(context);
        this.A01 = (InterfaceC6660NQf) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(2056302908);
        csz.A0q(layoutInflater, 0);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            this.A02 = (PhotoUploadComponent) bundle2.getParcelable("photo_upload_photo_fragment");
        }
        View viewInflate = layoutInflater.inflate(2132803702, viewGroup, false);
        05s.A08(-1396846884, iA02);
        return viewInflate;
    }
}
