package X;

import com.facebook.rp.platform.metaai.rsys.voicestate.VoiceNotification;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1F implements NRB {
    public VoiceNotification A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N1F) && csz.areEqual(this.A00, ((N1F) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ShowNotification(notification=", this.A00);
    }
}
