package X;

import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.quickpromotion.ThreadActionSystemBanner;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPP implements Hlt {
    public final int $t;
    public final Object A00;

    public KPP(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final void onDismiss() {
        if (this.$t != 0) {
            RpL rpL = ((JSY) this.A00).A01;
            if (rpL != null) {
                rpL.A07((java.util.Map) null);
                return;
            }
            return;
        }
        19I.A0H(((ThreadActionSystemBanner) this.A00).A03);
        1Dn r0 = 4ct.A04;
        FbSharedPreferences fbSharedPreferencesA0K = 18m.A0K();
        1Dn r2 = 4ct.A03;
        18l.A1L(fbSharedPreferencesA0K.edit(), r2, 18k.A05(fbSharedPreferencesA0K, r2));
    }
}
