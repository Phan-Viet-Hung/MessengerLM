package X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;

/* JADX INFO: renamed from: X.KOt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0040KOt implements InterfaceC0753Kp4 {
    public final /* synthetic */ HtI A00;

    public C0040KOt(HtI htI) {
        this.A00 = htI;
    }

    @Override // X.InterfaceC0753Kp4
    public void FJB(int i) {
        FJC(null, null, null, null, null, i, -1L, false, false);
    }

    @Override // X.InterfaceC0753Kp4
    public void FJC(ThreadCustomization threadCustomization, UserKey userKey, Capabilities capabilities, CompositeThreadThemeInfo compositeThreadThemeInfo, Boolean bool, int i, long j, boolean z, boolean z2) {
        int i2 = I0R.A0N;
        HtI htI = this.A00;
        int i3 = HtI.A0S;
        0V3 r0 = htI.A0M;
        ThreadKey threadKeyA0Q = HqB.A0Q(r0);
        String str = HqA.A0T(r0).A03;
        boolean zA1U = 18n.A1U(bool);
        csz.A0n(threadKeyA0Q);
        I0R i0r = new I0R();
        Bundle bundleA0C = HqD.A0C(threadKeyA0Q);
        bundleA0C.putParcelable("for_participant", userKey);
        bundleA0C.putInt("fragment_key", i);
        bundleA0C.putBoolean("open_secondary_surface_directly", z);
        bundleA0C.putString("thread_view_session_id", str);
        bundleA0C.putParcelable("composite_thread_theme_info", compositeThreadThemeInfo);
        bundleA0C.putParcelable("thread_customization", threadCustomization);
        bundleA0C.putBoolean("is_limit_sharing_enabled", zA1U);
        bundleA0C.putParcelable("thread_capabilities", capabilities);
        bundleA0C.putLong("current_normal_theme_id", j);
        bundleA0C.putBoolean("is_spectra_thread", z2);
        i0r.setArguments(bundleA0C);
        08j r1 = HqC.A0E(htI);
        r1.A0N(i0r, HtI.A0S);
        r1.A0X((String) null);
        r1.A07();
    }
}
