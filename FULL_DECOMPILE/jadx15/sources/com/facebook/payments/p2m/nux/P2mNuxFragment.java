package com.facebook.payments.p2m.nux;

import X.001;
import X.05s;
import X.0S4;
import X.18k;
import X.1PS;
import X.1Pk;
import X.1uG;
import X.C3295Lql;
import X.Fv8;
import X.Q9h;
import X.csz;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class P2mNuxFragment extends SlidingSheetFullScreenDialogFragment {
    public FbUserSession A00;
    public Q9h A01;

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-1403634808);
        super.onCreate(bundle);
        this.A00 = Fv8.A0E(this);
        05s.A08(-1304567890, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        IllegalStateException illegalStateExceptionA0Q;
        int i;
        int iA02 = 05s.A02(-1504610151);
        csz.A0n(layoutInflater);
        Context context = layoutInflater.getContext();
        csz.A0p(context);
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            P2mNuxModel p2mNuxModel = (P2mNuxModel) bundle2.getParcelable("nux_data");
            if (p2mNuxModel != null) {
                new 1PS(context, (1uG) null, (1Pk) null);
                int i2 = C3295Lql.A03;
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                Q9h q9h = this.A01;
                C3295Lql c3295Lql = new C3295Lql();
                c3295Lql.A00 = fbUserSession;
                c3295Lql.A02 = p2mNuxModel;
                c3295Lql.A01 = q9h;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c3295Lql);
                05s.A08(-615619005, iA02);
                return lithoView;
            }
            illegalStateExceptionA0Q = 001.A0Q("Required value was null.");
            i = -1374419874;
        } else {
            illegalStateExceptionA0Q = 001.A0Q("Required value was null.");
            i = -570584172;
        }
        05s.A08(i, iA02);
        throw illegalStateExceptionA0Q;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        csz.A0n(dialogInterface);
        super/*X.09m*/.onDismiss(dialogInterface);
    }
}
