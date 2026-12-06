package X;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.common.photos.viewer.StatusMediaViewerDialogFragment;
import com.facebook.presence.status.data.model.StatusElementModel;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1787LFe extends 38y implements 5o5 {
    public static final String __redex_internal_original_name = "StatusMediaViewerFragment";
    public StatusElementModel.StatusPhotoElementModel A00;
    public String A01;
    public String A02;
    public int A03;
    public 5KX A04;
    public LithoView A05;
    public boolean A06;
    public final 19I A07 = 19H.A00(131418);

    public static final void A01(C1787LFe c1787LFe) {
        0YG parentFragmentManager;
        09m r1;
        Bundle bundleA06 = 001.A06();
        bundleA06.putParcelable("result_photo_element", c1787LFe.A00);
        FragmentActivity activity = c1787LFe.getActivity();
        if (activity == null || (parentFragmentManager = activity.DCY()) == null) {
            parentFragmentManager = c1787LFe.getParentFragmentManager();
        }
        parentFragmentManager.A1T("status_media_viewer_result_key", bundleA06);
        09m r2 = ((Fragment) c1787LFe).mParentFragment;
        if ((r2 instanceof StatusMediaViewerDialogFragment) && (r1 = r2) != null) {
            r1.A1O();
            return;
        }
        5KX r0 = c1787LFe.A04;
        if (r0 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        if (r0.E4M()) {
            5KX r3 = c1787LFe.A04;
            if (r3 == null) {
                csz.A0x("contentViewManager");
                throw 0S4.createAndThrow();
            }
            r3.FUl("StatusPhotoFullScreenFragment", true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    public static final void A02(C1787LFe c1787LFe) {
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        String str = c1787LFe.A01;
        if (str == null) {
            str = "";
        }
        String str2 = c1787LFe.A02;
        if (str2 == null || QJX.A19(str2)) {
            str2 = null;
        } else {
            190.A03(98874);
            FbUserSession fbUserSessionA0E = Fv8.A0E(c1787LFe);
            Object objA0y = AbstractC1600L6t.A0y();
            csz.A0n(fbUserSessionA0E);
            csz.A0o(objA0y);
            if (objA0y != 0ry.A09 || !18k.A1Y(1B2.A06(), 72342522187034111L)) {
                str2 = null;
            }
        }
        C5215Mjr c5215Mjr = (C5215Mjr) 19I.A0F(c1787LFe.A07);
        int i = c1787LFe.A03;
        boolean zA1T = 001.A1T(str2);
        if (i != 0 && i == c5215Mjr.A00) {
            AbstractC1602L6v.A0n(c5215Mjr.A04).markerAnnotate(971379721, "preview_available", zA1T);
        }
        boolean z = c1787LFe.A06;
        int i2 = c1787LFe.A03;
        boolean zA1W = 001.A1W(AbstractC1600L6t.A0y(), 0ry.A05);
        C6559NMh c6559NMhA02 = C6559NMh.A02(c1787LFe, 71);
        C6559NMh c6559NMhA03 = C6559NMh.A02(c1787LFe, 72);
        csz.A0o(migColorSchemeA0H);
        C3421Lsn c3421Lsn = new C3421Lsn();
        c3421Lsn.A02 = str;
        c3421Lsn.A01 = migColorSchemeA0H;
        c3421Lsn.A04 = c6559NMhA02;
        c3421Lsn.A05 = c6559NMhA03;
        c3421Lsn.A06 = z;
        c3421Lsn.A07 = zA1W;
        c3421Lsn.A03 = str2;
        c3421Lsn.A00 = i2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoView = c1787LFe.A05;
        if (lithoView != null) {
            lithoView.A11(c3421Lsn);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    public void A1e(Bundle bundle) {
        boolean z;
        Bundle bundle2 = ((Fragment) this).mArguments;
        this.A01 = bundle2 != null ? bundle2.getString("photo_url") : null;
        Bundle bundle3 = ((Fragment) this).mArguments;
        this.A02 = bundle3 != null ? bundle3.getString("preview_url") : null;
        Bundle bundle4 = ((Fragment) this).mArguments;
        if (bundle4 != null) {
            z = bundle4.getBoolean("is_creation");
        }
        this.A06 = z;
        Bundle bundle5 = ((Fragment) this).mArguments;
        this.A03 = bundle5 != null ? bundle5.getInt("qpl_key") : 0;
    }

    public boolean EPP() {
        A01(this);
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1374052639);
        LithoView lithoView = new LithoView(new 1PS(requireContext(), (1uG) null, (1Pk) null), (AttributeSet) null);
        this.A05 = lithoView;
        A02(this);
        05s.A08(1089539581, iA02);
        return lithoView;
    }

    public void onDestroy() {
        int iA02 = 05s.A02(-1183241089);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        FragmentActivity activity = getActivity();
        if (!18n.A1U(activity != null ? Boolean.valueOf(activity.isChangingConfigurations()) : null)) {
            C5215Mjr c5215Mjr = (C5215Mjr) 19I.A0F(this.A07);
            int i = this.A03;
            if (i != 0 && i == c5215Mjr.A00) {
                C5215Mjr.A01(c5215Mjr, (short) 4);
            }
        }
        05s.A08(-1997074759, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A04 = new 5Gd(view);
    }
}
