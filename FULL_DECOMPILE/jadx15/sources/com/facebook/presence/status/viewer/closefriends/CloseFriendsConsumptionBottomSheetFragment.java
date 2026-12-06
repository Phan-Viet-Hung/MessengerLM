package com.facebook.presence.status.viewer.closefriends;

import X.001;
import X.05s;
import X.18m;
import X.1Jx;
import X.1PS;
import X.7Br;
import X.AbstractC4931Me1;
import X.C3422Lso;
import X.C6559NMh;
import X.C6571NMt;
import X.EnumC4238MHn;
import X.GgE;
import X.Gsf;
import X.L7M;
import X.L7W;
import X.M1J;
import X.M1K;
import X.M1L;
import X.MIS;
import X.csz;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CloseFriendsConsumptionBottomSheetFragment extends MigBottomSheetDialogFragment {
    public FbUserSession A00;
    public UserKey A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public static final MIS A03(Bundle bundle) {
        int i = bundle.getInt("state_type");
        if (i == 1) {
            return new M1L(7Br.A11(bundle, "creator_name", ""), 7Br.A11(bundle, "creator_first_name", ""), bundle.getString("creator_profile_pic_url"), 7Br.A11(bundle, "audience_list_id", ""), 7Br.A11(bundle, "audience_list_name", ""), 7Br.A11(bundle, "audience_list_emoji", ""));
        }
        String strA11 = 7Br.A11(bundle, "creator_name", "");
        String strA12 = 7Br.A11(bundle, "creator_first_name", "");
        String string = bundle.getString("creator_profile_pic_url");
        return i != 2 ? new M1K(strA11, strA12, string) : new M1J(strA11, strA12, string);
    }

    public Gsf A1p() {
        return new GgE();
    }

    public 1Jx A23(1PS r10) {
        MIS misA03 = A03(requireArguments());
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw 001.A0Q("Required value was null.");
        }
        UserKey userKey = this.A01;
        if (userKey == null) {
            throw 001.A0Q("Required value was null.");
        }
        Function0 function0 = this.A03;
        L7M l7mA00 = function0 != null ? L7M.A00(function0, this, misA03, fbUserSession, 25) : null;
        L7W l7w = C3422Lso.A08;
        C6571NMt c6571NMtA02 = C6571NMt.A02(misA03, fbUserSession, this, 64);
        C6559NMh c6559NMhA02 = C6559NMh.A02(this, 167);
        C6571NMt c6571NMtA03 = C6571NMt.A02(misA03, fbUserSession, this, 65);
        csz.A0f(migColorSchemeA0H);
        C3422Lso c3422Lso = new C3422Lso();
        c3422Lso.A02 = misA03;
        c3422Lso.A00 = fbUserSession;
        c3422Lso.A01 = migColorSchemeA0H;
        c3422Lso.A03 = userKey;
        c3422Lso.A04 = c6571NMtA02;
        c3422Lso.A06 = l7mA00;
        c3422Lso.A05 = c6559NMhA02;
        c3422Lso.A07 = c6571NMtA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3422Lso;
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-1599503414);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        this.A04 = bundle != null ? bundle.getBoolean("cf_logged_impression") : false;
        this.A05 = bundle != null ? bundle.getBoolean("cf_taken_action") : false;
        05s.A08(-1496121500, iA02);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        FbUserSession fbUserSession;
        csz.A0n(dialogInterface);
        FragmentActivity activity = getActivity();
        boolean z = false;
        if (activity != null && activity.isChangingConfigurations()) {
            z = true;
        }
        super/*X.09m*/.onDismiss(dialogInterface);
        if (z || (fbUserSession = this.A00) == null || !this.A04 || this.A05 || this.A06) {
            return;
        }
        this.A06 = true;
        AbstractC4931Me1.A00(null, EnumC4238MHn.CF_CONSUMPTION_SHEET_DISMISS, fbUserSession, A03(requireArguments()));
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onSaveInstanceState(bundle);
        bundle.putBoolean("cf_logged_impression", this.A04);
        bundle.putBoolean("cf_taken_action", this.A05);
    }
}
