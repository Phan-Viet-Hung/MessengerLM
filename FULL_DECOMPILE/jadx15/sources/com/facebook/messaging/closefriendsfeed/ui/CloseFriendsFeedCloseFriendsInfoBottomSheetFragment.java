package com.facebook.messaging.closefriendsfeed.ui;

import X.001;
import X.04K;
import X.05s;
import X.0Up;
import X.0YG;
import X.18k;
import X.18m;
import X.1Jx;
import X.1PS;
import X.4HW;
import X.7Bs;
import X.AU3;
import X.AbstractC1600L6t;
import X.C1629L7w;
import X.C3405LsX;
import X.C6569NMr;
import X.GDa;
import X.GEc;
import X.GgE;
import X.Gr9;
import X.Gsf;
import X.Hlz;
import X.InterfaceC0806Kpw;
import X.M1J;
import X.M1K;
import X.M1L;
import X.MIS;
import X.U6q;
import X.Uvi;
import X.csz;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CloseFriendsFeedCloseFriendsInfoBottomSheetFragment extends MigBottomSheetDialogFragment {
    public int A00;
    public Function0 A01;
    public boolean A02;

    public static final U6q A03(Bundle bundle) {
        U6q u6qA1C;
        String string = bundle.getString("content_type");
        if (string != null) {
            try {
                u6qA1C = U6q.valueOf(string);
            } catch (Throwable th) {
                u6qA1C = 4HW.A1C(th);
            }
            if (u6qA1C instanceof 04K) {
                u6qA1C = null;
            }
            U6q u6q = u6qA1C;
            if (u6q != null) {
                return u6q;
            }
        }
        return U6q.A02;
    }

    public Gsf A1p() {
        return new GgE();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public Hlz A1q(1PS r13) throws 0Up {
        int i;
        Resources resourcesA0A = 7Bs.A0A(this);
        csz.A0a(resourcesA0A);
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle == null || !bundle.getBoolean("redesign_enabled")) {
            return null;
        }
        Uvi uviA03 = Uvi.A03();
        String string = bundle.getString("creator_name");
        if (string == null) {
            string = "";
        }
        String strA05 = uviA03.A05(string);
        int iOrdinal = A03(bundle).ordinal();
        if (iOrdinal == 0) {
            i = 2132020729;
        } else if (iOrdinal == 1) {
            i = 2132020731;
        } else if (iOrdinal == 2) {
            i = 2132020732;
        } else {
            if (iOrdinal != 3) {
                throw 18k.A1A();
            }
            i = 2132020730;
        }
        return new GEc(new GDa((Gr9) null, (InterfaceC0806Kpw) null, 4HW.A0y(resourcesA0A, strA05, i), (CharSequence) null, (List) null, true));
    }

    public 1Jx A23(1PS r15) {
        MIS m1l;
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle == null) {
            return AbstractC1600L6t.A0P();
        }
        String string = bundle.getString("creator_name");
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString("creator_first_name");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundle.getString("creator_profile_pic_url");
        int i = bundle.getInt("state_type");
        if (i != 1) {
            m1l = i != 2 ? new M1K(string, string2, string3) : new M1J(string, string2, string3);
        } else {
            String string4 = bundle.getString("audience_list_id");
            if (string4 == null) {
                string4 = "";
            }
            String string5 = bundle.getString("audience_list_name");
            if (string5 == null) {
                string5 = "";
            }
            String string6 = bundle.getString("audience_list_emoji");
            if (string6 == null) {
                string6 = "";
            }
            m1l = new M1L(string, string2, string3, string4, string5, string6);
        }
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        String string7 = bundle.getString("author_id");
        if (string7 == null) {
            string7 = "";
        }
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
        A03(bundle);
        boolean z = bundle.getBoolean("redesign_enabled");
        C1629L7w c1629L7wA03 = m1l instanceof M1L ? C1629L7w.A03(this, 55) : null;
        AU3 au3 = C3405LsX.A07;
        C6569NMr c6569NMrA03 = C6569NMr.A03(m1l, this, 69);
        csz.A0o(migColorSchemeA0H);
        csz.A0i(fbUserSession);
        C3405LsX c3405LsX = new C3405LsX();
        c3405LsX.A02 = m1l;
        c3405LsX.A01 = migColorSchemeA0H;
        c3405LsX.A04 = c6569NMrA03;
        c3405LsX.A05 = c1629L7wA03;
        c3405LsX.A03 = string7;
        c3405LsX.A00 = fbUserSession;
        c3405LsX.A06 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3405LsX;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        csz.A0n(dialogInterface);
        if (!this.A02) {
            int i = this.A00;
            this.A02 = true;
            0YG parentFragmentManager = getParentFragmentManager();
            Bundle bundleA06 = 001.A06();
            bundleA06.putInt("action", i);
            Bundle bundle = ((Fragment) this).mArguments;
            bundleA06.putString("author_id", bundle != null ? bundle.getString("author_id") : null);
            parentFragmentManager.A1T("close_friends_feed_close_friends_info_result", bundleA06);
        }
        super/*X.09m*/.onDismiss(dialogInterface);
    }

    public void onStart() {
        int iA02 = 05s.A02(1170436947);
        super/*X.09m*/.onStart();
        Function0 function0 = this.A01;
        if (function0 != null) {
            this.A01 = null;
            function0.invoke();
        }
        05s.A08(-3146981, iA02);
    }
}
