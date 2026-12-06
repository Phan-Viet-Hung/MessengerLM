package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.profile.ProfilePopoverFragment;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.popover.SimplePopoverFragment;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import java.util.Collections;
import java.util.HashSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0398Kct implements Runnable {
    public static final String __redex_internal_original_name = "MessengerProfileFragmentLauncher$launchProfile$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ 5KX A03;
    public final /* synthetic */ ProfileFragmentParams A04;
    public final /* synthetic */ K3b A05;

    public RunnableC0398Kct(Context context, 0YG r2, FbUserSession fbUserSession, 5KX r4, ProfileFragmentParams profileFragmentParams, K3b k3b) {
        this.A05 = k3b;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = r2;
        this.A03 = r4;
        this.A04 = profileFragmentParams;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x013e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0152  */
    /* JADX WARN: Code duplicated, block: B:35:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x016b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0171  */
    /* JADX WARN: Code duplicated, block: B:39:0x0175  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zE4M;
        1CW r0;
        1CW r11;
        ProfileBottomSheetFragment profileBottomSheetFragment;
        Bundle bundleA06;
        ThreadKey threadKeyA0c;
        User userA00;
        ProfilePopoverFragment profilePopoverFragment;
        ?? r4;
        K3b k3b = this.A05;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        0YG r8 = this.A01;
        5KX r9 = this.A03;
        ProfileFragmentParams profileFragmentParams = this.A04;
        if (r8 == null) {
            if (r9 != null) {
                zE4M = r9.E4M();
            }
            r0 = 1CW.A0G;
            r11 = profileFragmentParams.A02;
            if (r0 != r11 || 1CW.A0F == r11) {
                HashSet hashSetA13 = 001.A13();
                MigColorScheme migColorScheme = profileFragmentParams.A00;
                ParcelableSecondaryData parcelableSecondaryData = profileFragmentParams.A03;
                String str = profileFragmentParams.A05;
                String str2 = profileFragmentParams.A01().A02;
                2nh.A06(str2, "entryPoint");
                User userA01 = profileFragmentParams.A00();
                HashSet hashSetA0o = 4HX.A0o("user", hashSetA13, hashSetA13);
                Parcelable profileBottomSheetFragmentParams = new ProfileBottomSheetFragmentParams();
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A01 = migColorScheme;
                2nh.A06(str2, "entryPoint");
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A05 = str2;
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A04 = parcelableSecondaryData;
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A03 = r11;
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A00 = null;
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A06 = str;
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A02 = userA01;
                ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams).A07 = Collections.unmodifiableSet(hashSetA0o);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (r9 != null) {
                    profileBottomSheetFragment = new ProfileBottomSheetFragment();
                    profileBottomSheetFragment.A00 = r9;
                } else {
                    profileBottomSheetFragment = new ProfileBottomSheetFragment();
                }
                bundleA06 = 001.A06();
                bundleA06.putParcelable("profile_fragment_params", profileBottomSheetFragmentParams);
                profileBottomSheetFragment.setArguments(bundleA06);
                if (r8 != null) {
                    profileBottomSheetFragment.A1L(r8, "ProfileBottomSheetFragment");
                }
                190.A03(246771);
                19h.A01(context, 115064);
                threadKeyA0c = ThreadKey.A0c(str);
                if (threadKeyA0c == null) {
                    JlI.A00(profileBottomSheetFragment, KBh.A00(bundleA06, profileBottomSheetFragment, 42), fbUserSession, threadKeyA0c);
                } else if (r8 != null) {
                    profileBottomSheetFragment.A1L(r8, "ProfileBottomSheetFragment");
                }
            }
            190.A03(246771);
            if (r9 != null) {
                ContextualProfileLoggingData contextualProfileLoggingDataA01 = profileFragmentParams.A01();
                csz.A0a(contextualProfileLoggingDataA01);
                userA00 = profileFragmentParams.A00();
                String strA0u = HqA.A0u(userA00);
                profilePopoverFragment = new ProfilePopoverFragment();
                profilePopoverFragment.A1F(2, 2132869831);
                r4 = 0;
                ((SimplePopoverFragment) profilePopoverFragment).A06 = false;
                profilePopoverFragment.A02 = contextualProfileLoggingDataA01;
                profilePopoverFragment.A03 = strA0u;
                profilePopoverFragment.A01 = new CpM(r9, k3b);
                r9.FtV(profilePopoverFragment, "ProfileFragmentTag");
            } else {
                if (r8 == null) {
                    return;
                }
                userA00 = profileFragmentParams.A00();
                String strA0u2 = HqA.A0u(userA00);
                ContextualProfileLoggingData contextualProfileLoggingDataA02 = profileFragmentParams.A01();
                csz.A0a(contextualProfileLoggingDataA02);
                profilePopoverFragment = new ProfilePopoverFragment();
                profilePopoverFragment.A1F(2, 2132869831);
                r4 = 0;
                ((SimplePopoverFragment) profilePopoverFragment).A06 = false;
                profilePopoverFragment.A02 = contextualProfileLoggingDataA02;
                profilePopoverFragment.A03 = strA0u2;
                profilePopoverFragment.A1L(r8, "ProfileFragmentTag");
                ((JiO) 19I.A0F(k3b.A01)).A00 = true;
            }
            UserKey userKey = userA00.A0p;
            JlI jlI = new JlI();
            jlI.A00 = context;
            jlI.A02 = userKey;
            19I r1 = 19h.A01(context, 115064);
            jlI.A01 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = r4;
            KBW kbw = new KBW(4, fbUserSession, profileFragmentParams, profilePopoverFragment, jlI);
            LiveData liveDataA00 = Hry.A00((Hry) 19I.A0F(r1), jlI.A02);
            csz.A0o(liveDataA00);
            JOT jot = new JOT();
            jot.A01 = fbUserSession;
            jot.A00 = liveDataA00;
            jot.A02 = 4HW.A1B((boolean) r4);
            $StoreFenceHelper.DUMMY_VOLATILE = r4;
            LiveData liveData = jot.A00;
            if (liveData.hasActiveObservers()) {
                0sS.A0F("SingleEventAdapter", "Multiple observers registered but only one will be notified of changes.");
            }
            KBh.A01(profilePopoverFragment, liveData, kbw, jot, 34);
            return;
        }
        if (09Y.A00(context) == null || ((JiO) 19I.A0F(k3b.A01)).A00) {
            return;
        } else {
            zE4M = 08o.A01(r8);
        }
        if (!zE4M) {
            return;
        }
        r0 = 1CW.A0G;
        r11 = profileFragmentParams.A02;
        if (r0 != r11) {
        }
        HashSet hashSetA14 = 001.A13();
        MigColorScheme migColorScheme2 = profileFragmentParams.A00;
        ParcelableSecondaryData parcelableSecondaryData2 = profileFragmentParams.A03;
        String str3 = profileFragmentParams.A05;
        String str4 = profileFragmentParams.A01().A02;
        2nh.A06(str4, "entryPoint");
        User userA02 = profileFragmentParams.A00();
        HashSet hashSetA0o2 = 4HX.A0o("user", hashSetA14, hashSetA14);
        Parcelable profileBottomSheetFragmentParams2 = new ProfileBottomSheetFragmentParams();
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A01 = migColorScheme2;
        2nh.A06(str4, "entryPoint");
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A05 = str4;
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A04 = parcelableSecondaryData2;
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A03 = r11;
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A00 = null;
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A06 = str3;
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A02 = userA02;
        ((ProfileBottomSheetFragmentParams) profileBottomSheetFragmentParams2).A07 = Collections.unmodifiableSet(hashSetA0o2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (r9 != null) {
            profileBottomSheetFragment = new ProfileBottomSheetFragment();
            profileBottomSheetFragment.A00 = r9;
        } else {
            profileBottomSheetFragment = new ProfileBottomSheetFragment();
        }
        bundleA06 = 001.A06();
        bundleA06.putParcelable("profile_fragment_params", profileBottomSheetFragmentParams2);
        profileBottomSheetFragment.setArguments(bundleA06);
        if (r8 != null) {
            profileBottomSheetFragment.A1L(r8, "ProfileBottomSheetFragment");
        }
        190.A03(246771);
        19h.A01(context, 115064);
        threadKeyA0c = ThreadKey.A0c(str3);
        if (threadKeyA0c == null) {
            JlI.A00(profileBottomSheetFragment, KBh.A00(bundleA06, profileBottomSheetFragment, 42), fbUserSession, threadKeyA0c);
        } else if (r8 != null) {
            profileBottomSheetFragment.A1L(r8, "ProfileBottomSheetFragment");
        }
    }
}
