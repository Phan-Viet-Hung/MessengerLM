package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.analytics.ttrc.surface.threadsettings.event.ShowThreadSettings;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.UUID;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KWu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0244KWu implements 78K {
    public final Context A00;
    public final 391 A01;
    public final InterfaceC6742NTk A02;
    public final 6GE A03;
    public final Jq9 A04;
    public final 4nJ A05;

    public C0244KWu(Context context, 391 r2, InterfaceC6742NTk interfaceC6742NTk, 6GE r4, Jq9 jq9, 4nJ r6) {
        csz.A0g(jq9);
        this.A03 = r4;
        this.A00 = context;
        this.A05 = r6;
        this.A04 = jq9;
        this.A01 = r2;
        this.A02 = interfaceC6742NTk;
    }

    public /* synthetic */ void E8v(Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, String str, int i) {
        csz.A0o(fbUserSession);
        csz.A0g(fragment);
        E8w(fragment, fbUserSession, threadKey, str, i, false);
    }

    public void E8w(Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, String str, int i, boolean z) {
        UUID uuid;
        csz.A0n(fbUserSession);
        csz.A0f(fragment);
        if (threadKey != null) {
            long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
            391 r4 = this.A01;
            String string = null;
            if (r4 != null && (uuid = ((64A) r4.A01(98709)).A05) != null) {
                string = uuid.toString();
            }
            View view = fragment.mView;
            if (view != null) {
                B2t.A01(view);
                5mG r3 = 1KK.A00(fbUserSession);
                Context context = fragment.getContext();
                Integer num = 0Rv.A01;
                r3.FOQ(new ShowThreadSettings(context, threadKey, num, str, hTE.A01(threadKey)));
                6jE.A01(this.A00, threadKey, (6jE) 195.A02(115680), num, str);
                String strA0f = 18l.A0f();
                Fragment fragmentA00 = this.A04.A00(threadKey, string, strA0f, i);
                fragmentA00.A1j(jNow, str, "fragment");
                InterfaceC6742NTk interfaceC6742NTk = this.A02;
                if (interfaceC6742NTk == null || !(fragment instanceof 38y)) {
                    5KX r1 = 2C2.A00(view);
                    if (r1.E4M()) {
                        190.A03(115677);
                        fragment.requireContext();
                        Jxi.A00(fbUserSession, threadKey).A06(fbUserSession, threadKey, str, strA0f, true);
                        r1.FtV(fragmentA00, "thread_settings_fragment");
                        return;
                    }
                    return;
                }
                EHC(fragmentA00, fbUserSession, (38y) fragment, threadKey);
                boolean z2 = !interfaceC6742NTk.E6I();
                if (!interfaceC6742NTk.Fu5(fragmentA00)) {
                    0sS.A0F("MessengerThreadSettingsFragmentLauncher", "Thread sheet could not show thread settings");
                    return;
                }
                190.A03(115677);
                fragment.requireContext();
                Jxi.A00(fbUserSession, threadKey).A06(fbUserSession, threadKey, str, strA0f, z2);
            }
        }
    }

    public /* synthetic */ void E8x(Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey) {
        E8w(fragment, fbUserSession, threadKey, "thread_header", 0, false);
    }

    public void EHC(Fragment fragment, FbUserSession fbUserSession, 38y r8, ThreadKey threadKey) {
        if (fragment instanceof I00) {
            6GE r4 = this.A03;
            Context context = this.A00;
            4nJ r2 = this.A05;
            InterfaceC6742NTk interfaceC6742NTk = this.A02;
            KPI kpi = new KPI();
            kpi.A01 = fbUserSession;
            kpi.A02 = r8;
            kpi.A05 = r4;
            kpi.A03 = threadKey;
            kpi.A00 = context;
            kpi.A06 = r2;
            kpi.A04 = interfaceC6742NTk;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            HtI htI = (I00) fragment;
            htI.A06 = kpi;
            HtI.A03(htI);
        }
    }
}
