package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.attachreceipt.models.BankDetailsComponent;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFG extends 38y {
    public static final String __redex_internal_original_name = "AttachReceiptBankDetailsFragment";
    public FbUserSession A00;
    public LE2 A01;
    public BankDetailsComponent A02;
    public ImmutableList A03;
    public final 19I A04 = 19H.A00(196855);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:20:0x00d3  */
    public void A1Y(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) throws 0S4 {
        int i;
        csz.A0q(layoutInflater, 0);
        super.A1Y(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            MigColorScheme migColorScheme = (MigColorScheme) 190.A03(114706);
            TextView textViewA0D = Dhk.A0D(view, 2131427808);
            TextView textViewA0D2 = Dhk.A0D(view, 2131427807);
            BankDetailsComponent bankDetailsComponent = this.A02;
            if (bankDetailsComponent != null) {
                textViewA0D.setText(bankDetailsComponent.A02);
                BankDetailsComponent bankDetailsComponent2 = this.A02;
                csz.A0p(bankDetailsComponent2);
                textViewA0D2.setText(bankDetailsComponent2.A01);
                AbstractC1601L6u.A1L(textViewA0D, migColorScheme);
                textViewA0D2.setTextColor(migColorScheme.Cyd());
            }
            if (this.A03 != null) {
                RecyclerView recyclerViewRequireViewById = view.requireViewById(2131427809);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                LE2 le2 = new LE2();
                le2.A00 = fbUserSession;
                le2.A04 = 001.A0z();
                le2.A01 = 19H.A00(196855);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = le2;
                recyclerViewRequireViewById.A1H(new LinearLayoutManager(view.getContext()));
                recyclerViewRequireViewById.A1A(this.A01);
                ImmutableList immutableList = this.A03;
                csz.A0p(immutableList);
                int iMin = Math.min(immutableList.size(), 4);
                LE2 le3 = this.A01;
                csz.A0p(le3);
                ImmutableList immutableList2 = this.A03;
                csz.A0p(immutableList2);
                ImmutableList immutableListSubList = immutableList2.subList(0, iMin);
                csz.A0a(immutableListSubList);
                le3.A04 = immutableListSubList;
                le3.A07();
            }
            MigColorScheme migColorScheme2 = (MigColorScheme) 190.A03(114706);
            TextView textViewA0D3 = Dhk.A0D(view, 2131427806);
            textViewA0D3.setTextColor(migColorScheme2.C4J());
            LE2 le4 = this.A01;
            if (le4 != null && this.A03 != null) {
                int size = le4.A04.size();
                ImmutableList immutableList3 = this.A03;
                csz.A0p(immutableList3);
                i = size >= immutableList3.size() ? 8 : 0;
            }
            textViewA0D3.setVisibility(i);
            textViewA0D3.setOnClickListener(new ViewOnClickListenerC5437Mps(textViewA0D3, this, 5));
        }
    }

    public void A1e(Bundle bundle) {
        this.A00 = Fv8.A0E(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-205607997);
        csz.A0q(layoutInflater, 0);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            this.A02 = (BankDetailsComponent) bundle2.getParcelable("bank_details_param_key");
        }
        BankDetailsComponent bankDetailsComponent = this.A02;
        if (bankDetailsComponent != null) {
            this.A03 = bankDetailsComponent.A00;
        }
        View viewInflate = layoutInflater.inflate(2132803695, viewGroup, false);
        05s.A08(-602458385, iA02);
        return viewInflate;
    }
}
