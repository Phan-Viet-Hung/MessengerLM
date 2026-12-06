package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButton;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.payments.p2m.attachreceipt.ui.PhotoPermissionRequestView;
import com.facebook.payments.p2m.attachreceipt.ui.PhotoPickerEmptyView;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFQ extends 38y {
    public static final String __redex_internal_original_name = "PhotoPickerBodyFragment";
    public FbUserSession A00;
    public InterfaceC6661NQg A01;
    public PhotoPickerEmptyView A02;
    public RecyclerView A03;
    public final 19I A04 = 19h.A02(this, 148881);
    public final 19I A06 = 19h.A00(32860);
    public final 19I A05 = 19H.A00(196855);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A01(LFQ lfq) throws 0S4 {
        if (lfq.A03 != null) {
            FbUserSession fbUserSession = lfq.A00;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            C4618MWs c4618MWs = new C4618MWs(lfq);
            LE3 le3 = new LE3();
            le3.A01 = fbUserSession;
            le3.A02 = c4618MWs;
            le3.A04 = 001.A0z();
            le3.A00 = -1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            RecyclerView recyclerView = lfq.A03;
            if (recyclerView != null) {
                recyclerView.A1H(new GridLayoutManager(recyclerView.getContext(), 3));
            }
            RecyclerView recyclerView2 = lfq.A03;
            if (recyclerView2 != null) {
                recyclerView2.A1A(le3);
            }
            CustomFrameLayout customFrameLayout = lfq.A02;
            if (customFrameLayout != null) {
                customFrameLayout.setVisibility(0);
                PhotoPickerEmptyView photoPickerEmptyView = lfq.A02;
                if (photoPickerEmptyView != null) {
                    if (lfq.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    LithoView lithoView = photoPickerEmptyView.A00;
                    if (lithoView != null) {
                        lithoView.A12(new C1834LHb(ady.AG0, EnumC4248MHx.SIZE_24, EnumC4250MHz.FILLED, 1js.A1J, null, false));
                    }
                    BetterTextView betterTextView = photoPickerEmptyView.A01;
                    if (betterTextView != null) {
                        betterTextView.setText(2132023103);
                    }
                }
            }
            0MK r2 = lfq.A04.A00;
            ((PTm) r2.get()).A00 = new Z1g(le3, lfq, 1);
            PTm pTm = (PTm) r2.get();
            FbUserSession fbUserSession2 = lfq.A00;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            pTm.A01(fbUserSession2, new LocalMediaLoaderParams(LocalMediaLoaderParams.A08, (String) null, Integer.MAX_VALUE, false, true, false));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.facebook.payments.p2m.attachreceipt.ui.PhotoPermissionRequestView, java.lang.Object] */
    public void A1Y(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) throws 0S4 {
        csz.A0q(layoutInflater, 0);
        super.A1Y(bundle, layoutInflater, view, viewGroup);
        Context context = getContext();
        if (view == null || context == null) {
            return;
        }
        this.A03 = view.findViewById(2131431028);
        this.A02 = (PhotoPickerEmptyView) view.findViewById(2131431027);
        ?? r1 = (PhotoPermissionRequestView) view.findViewById(2131431031);
        5w3 r7 = ((4yC) 19I.A0F(this.A06)).A00(context);
        if (r1 != 0) {
            if (r7.DoJ(7lh.A00(context, new String[]{000.A00(2)}))) {
                r1.setVisibility(8);
                A01(this);
                return;
            }
            r1.setVisibility(0);
            if (this.A00 == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            RvF rvF = new RvF(4, context, r7, this, (Object) r1);
            LithoView lithoView = r1.A01;
            if (lithoView != null) {
                lithoView.A12(new C1834LHb(ady.AG0, EnumC4248MHx.SIZE_24, EnumC4250MHz.FILLED, 1js.A1R, null, false));
            }
            BetterTextView betterTextView = r1.A02;
            if (betterTextView != null) {
                betterTextView.setText(2132028227);
            }
            LithoView lithoView2 = r1.A00;
            if (lithoView2 != null) {
                String string = lithoView2.getContext().getString(2132024470);
                Integer num = 0Rv.A00;
                lithoView2.A12(new FDSButton(null, null, num, 0Rv.A01, num, string, C6616NOn.A02(rvF, r1, 121), false, true, false));
            }
        }
    }

    public void A1e(Bundle bundle) {
        this.A00 = Fv8.A0E(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        csz.A0n(context);
        super.onAttach(context);
        this.A01 = (InterfaceC6661NQg) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1518781538);
        csz.A0q(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(2132804891, viewGroup, false);
        05s.A08(-823229156, iA02);
        return viewInflate;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(527213963);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        RecyclerView recyclerView = this.A03;
        if (recyclerView != null) {
            recyclerView.A1H((6C7) null);
        }
        RecyclerView recyclerView2 = this.A03;
        if (recyclerView2 != null) {
            recyclerView2.A1A((3DA) null);
        }
        this.A03 = null;
        this.A02 = null;
        05s.A08(674744215, iA02);
    }
}
