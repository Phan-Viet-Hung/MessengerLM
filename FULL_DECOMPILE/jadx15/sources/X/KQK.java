package X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingTeeHandshakeHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQK implements InterfaceC0693Ko6 {
    public final /* synthetic */ AdvancedSafeBrowsingTeeHandshakeHandler A00;

    public KQK(AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler) {
        this.A00 = advancedSafeBrowsingTeeHandshakeHandler;
    }

    @Override // X.InterfaceC0693Ko6
    public void F2M(boolean z) {
        this.A00.A02.A01(z ? "processing_ruleset_success" : "processing_ruleset_failure");
    }
}
