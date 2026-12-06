package X;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1795LFn extends 38y implements 5Vz, 1oT {
    public static final String __redex_internal_original_name = "UgcAiBotPickerLeftNavFoaNativeFragment";
    public FbUserSession A00;
    public 5KX A01;
    public HoA A02;
    public final Hsu A03 = new Hsu((5fN) null);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1e(Bundle bundle) throws 0S4 {
        FbUserSession fbUserSessionA0E = Fv8.A0E(this);
        this.A00 = fbUserSessionA0E;
        if (fbUserSessionA0E == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        this.A02 = 5Mb.A01(fbUserSessionA0E);
    }

    public String AaE() {
        String str = ((Fragment) this).mTag;
        if (str != null) {
            return str;
        }
        throw 001.A0P();
    }

    public DrawerFolderKey BYQ() {
        return new AiHomeDrawerFolderKey(1CW.A08);
    }

    public void Fhm(5fN r2) {
        csz.A0n(r2);
        this.A03.A00 = r2;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1962938353);
        FragmentContainerView fragmentContainerView = new FragmentContainerView(requireContext());
        fragmentContainerView.setId(R.id.content);
        18l.A11(fragmentContainerView, -1);
        05s.A08(1720318463, iA02);
        return fragmentContainerView;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        String string;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = new 5Gd(this);
        MBW mbw = MBW.AI_HOME_MSGR;
        Bundle bundle2 = ((Fragment) this).mArguments;
        7HZ r0 = (bundle2 == null || (string = bundle2.getString("arg_entry_point")) == null) ? null : 7HZ.valueOf(string);
        String strName = r0 != null ? r0.name() : null;
        EnumC4098MBs enumC4098MBs = EnumC4098MBs.GRID_HORIZONTAL_SECTIONS;
        AiStudioHomeParams aiStudioHomeParams = new AiStudioHomeParams();
        aiStudioHomeParams.A05 = mbw;
        aiStudioHomeParams.A06 = strName;
        aiStudioHomeParams.A07 = false;
        aiStudioHomeParams.A08 = true;
        aiStudioHomeParams.A04 = enumC4098MBs;
        aiStudioHomeParams.A00 = 0.75f;
        aiStudioHomeParams.A01 = 0;
        aiStudioHomeParams.A03 = 0;
        aiStudioHomeParams.A02 = 4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        N18 n18 = new N18(this);
        C4004M8b c4004M8b = new C4004M8b();
        c4004M8b.setArguments(AbstractC5257Mkj.A00(aiStudioHomeParams, null, fbUserSession));
        c4004M8b.A00 = n18;
        08j r1 = HqC.A0E(this);
        r1.A0O(c4004M8b, R.id.content);
        r1.A06();
    }
}
