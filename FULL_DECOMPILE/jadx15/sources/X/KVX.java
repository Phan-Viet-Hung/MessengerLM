package X;

import android.preference.Preference;
import android.preference.TwoStatePreference;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVX implements 5yh {
    public final /* synthetic */ Preference A00;
    public final /* synthetic */ 1rW A01;

    public KVX(Preference preference, 1rW r2) {
        this.A00 = preference;
        this.A01 = r2;
    }

    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, 1Dh r5) {
        csz.A0o(r5);
        Preference preference = this.A00;
        if (preference instanceof Whs) {
            1rW r1 = this.A01;
            ((TwoStatePreference) preference).setChecked(18l.A1X(1rW.A02(r1), r5));
            1rW.A0F(r1);
        }
    }
}
