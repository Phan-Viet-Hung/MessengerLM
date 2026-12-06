package X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.unsend.unsendwarningbanner.UnsendWarningBanner;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: renamed from: X.KVb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0203KVb implements 5yh, 5iC {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C0203KVb(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A03 = obj4;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
    }

    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, 1Dh r8) {
        if (this.$t != 0) {
            UnsendWarningBanner unsendWarningBanner = (UnsendWarningBanner) this.A03;
            ThreadSummary threadSummary = (ThreadSummary) this.A01;
            ThreadKey threadKeyA0S = 18k.A0S(threadSummary);
            B6N b6n = unsendWarningBanner.A05;
            if (!b6n.A02() || !19I.A0C(b6n.A00).BA7(1FI.A07(threadKeyA0S), false)) {
                InterfaceC0807Kpx.A00(this.A02);
                return;
            } else {
                UnsendWarningBanner.A00((Context) this.A00, unsendWarningBanner.A01, threadSummary, (InterfaceC0807Kpx) this.A02, unsendWarningBanner);
                return;
            }
        }
        csz.A0o(r8);
        1Dh r1 = (1Dh) this.A01;
        if (r1.equals(r8)) {
            Yoq yoq = (Yoq) this.A02;
            Object objDRA = ((FbSharedPreferences) this.A03).DRA(r1);
            if (!(objDRA instanceof Boolean) || objDRA == null) {
                objDRA = this.A00;
            }
            yoq.Fpa(objDRA);
        }
    }
}
