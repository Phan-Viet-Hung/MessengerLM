package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.ephemeralsecurityalerts.EphemeralSecurityAlertsRow;
import com.facebook.messaging.navigation.plugins.settingsfolder.folderitem.SettingsFolderItem;
import com.facebook.messaging.privacy.plugins.core.mesetting.PrivacyShortcutsSetting;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO7 implements AD8 {
    public final int $t;
    public final Object A00;

    public KO7(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void FE6() {
        InterfaceC0677Knq interfaceC0677Knq;
        switch (this.$t) {
            case 0:
                interfaceC0677Knq = ((EphemeralSecurityAlertsRow) this.A00).A03;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((SettingsFolderItem) this.A00).A03.EKg();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                interfaceC0677Knq = ((PrivacyShortcutsSetting) this.A00).A08;
                break;
            default:
                HqA.A1K(((MeSettingsDrawerHeaderImplementation) this.A00).A0B);
                return;
        }
        interfaceC0677Knq.G4Y();
    }
}
