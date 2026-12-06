package X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNI implements InterfaceC0809Kpz {
    public final /* synthetic */ ProfileBottomSheetFragment A00;

    public KNI(ProfileBottomSheetFragment profileBottomSheetFragment) {
        this.A00 = profileBottomSheetFragment;
    }

    @Override // X.InterfaceC0809Kpz
    public void EQX(5iq r18) {
        User userA00;
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams;
        1CW r2;
        ProfileBottomSheetFragment profileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        K5p k5pA00 = K5p.A00(profileBottomSheetFragment);
        if (profileBottomSheetFragment.A01 != null || (profileBottomSheetFragmentParams = profileBottomSheetFragment.A02) == null || (r2 = profileBottomSheetFragmentParams.A03) == null || r2 != 1CW.A0G) {
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) profileBottomSheetFragment).fbUserSession;
            ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams2 = profileBottomSheetFragment.A02;
            if (profileBottomSheetFragmentParams2 == null || (userA00 = profileBottomSheetFragmentParams2.A00()) == null) {
                throw 001.A0Q("Required value was null.");
            }
            k5pA00.A08(profileBottomSheetFragment.getParentFragmentManager(), fbUserSession, profileBottomSheetFragment.A01, JGJ.A0L, (JG8) null, (InterfaceC0697KoA) null, (InterfaceC0792Kph) null, (MigColorScheme) null, r18, userA00, false);
        } else {
            User userA01 = profileBottomSheetFragmentParams.A00();
            if (userA01 == null) {
                throw 001.A0Q("Required value was null.");
            }
            k5pA00.A06(profileBottomSheetFragment.getParentFragmentManager(), JGz.A02, ((BaseMigBottomSheetDialogFragment) profileBottomSheetFragment).fbUserSession, (ThreadSummary) null, JGJ.A0L, r18, userA01);
        }
        profileBottomSheetFragment.A1O();
    }

    @Override // X.InterfaceC0809Kpz
    public void EU5(String str) {
    }

    @Override // X.InterfaceC0809Kpz
    public void EU6(ParcelableSecondaryData parcelableSecondaryData, String str, String str2) {
        User userA00;
        ProfileBottomSheetFragment profileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = profileBottomSheetFragment.A02;
        if (profileBottomSheetFragmentParams == null || (userA00 = profileBottomSheetFragmentParams.A00()) == null) {
            throw 001.A0P();
        }
        if (userA00.A2G) {
            return;
        }
        ((K0x) Fv6.A13(profileBottomSheetFragment, 115629)).A02(((Fragment) profileBottomSheetFragment).mFragmentManager, ((BaseMigBottomSheetDialogFragment) profileBottomSheetFragment).fbUserSession, userA00, new ContextualProfileLoggingData((ThreadKey) null, RegularImmutableMap.A03, "", "", false));
        profileBottomSheetFragment.A1O();
        ((JuB) 19I.A0F(profileBottomSheetFragment.A07)).A02(((BaseMigBottomSheetDialogFragment) profileBottomSheetFragment).fbUserSession, "VIEW_PROFILE_ON_FACEBOOK");
    }

    @Override // X.InterfaceC0809Kpz
    public void EU7(String str) {
    }

    @Override // X.InterfaceC0809Kpz
    public void EZf(String str) {
        this.A00.A1O();
    }

    @Override // X.InterfaceC0809Kpz
    public void EZr(ThreadKey threadKey, String str) {
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams;
        User userA00;
        String str2;
        ProfileBottomSheetFragment profileBottomSheetFragment = this.A00;
        Long l = profileBottomSheetFragment.A04;
        ((JuB) 19I.A0F(profileBottomSheetFragment.A07)).A02(((BaseMigBottomSheetDialogFragment) profileBottomSheetFragment).fbUserSession, "MESSAGE");
        if (l != null && (profileBottomSheetFragmentParams = profileBottomSheetFragment.A02) != null && (userA00 = profileBottomSheetFragmentParams.A00()) != null && (str2 = userA00.A18) != null) {
            BEQ.A02.A00(l.longValue(), str2);
        }
        JuM juM = (JuM) 19I.A0F(profileBottomSheetFragment.A09);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) profileBottomSheetFragment).fbUserSession;
        ThreadSummary threadSummary = profileBottomSheetFragment.A01;
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams2 = profileBottomSheetFragment.A02;
        19I.A0I(profileBottomSheetFragment.A08, new KYE(l, threadKey, profileBottomSheetFragment, str, 8), juM.A01(profileBottomSheetFragment.requireContext(), fbUserSession, threadSummary, profileBottomSheetFragmentParams2 != null ? profileBottomSheetFragmentParams2.A00() : null));
    }

    @Override // X.InterfaceC0809Kpz
    public void Eb8() {
    }

    @Override // X.InterfaceC0809Kpz
    public void ElS() {
    }

    @Override // X.InterfaceC0809Kpz
    public void Enn(InterfaceC0777KpS interfaceC0777KpS) {
    }

    @Override // X.InterfaceC0809Kpz
    public void F0Q(InterfaceC0777KpS interfaceC0777KpS) {
    }

    @Override // X.InterfaceC0809Kpz
    public void F0U() {
    }
}
