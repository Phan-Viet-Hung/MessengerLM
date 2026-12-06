package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.spectra.plugins.settings.mesettings.spectraentry.SpectraEntrySetting;

/* JADX INFO: renamed from: X.KZq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0317KZq implements Runnable {
    public static final String __redex_internal_original_name = "SpectraEntrySetting$createSettingsRowItem$1";
    public final /* synthetic */ SpectraEntrySetting A00;

    public RunnableC0317KZq(SpectraEntrySetting spectraEntrySetting) {
        this.A00 = spectraEntrySetting;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SpectraEntrySetting spectraEntrySetting = this.A00;
        K1W k1w = spectraEntrySetting.A02;
        FbUserSession fbUserSession = spectraEntrySetting.A01;
        if (k1w.A00(fbUserSession, 0Rv.A01)) {
            190.A03(115174);
            0K2 r2 = 18l.A0G(fbUserSession).A5Z(Nc0.A00(38));
            if (r2.isSampled()) {
                HqD.A1B(r2, "event", "item_impression", "SpectraEntryNewBadge");
            }
        }
    }
}
