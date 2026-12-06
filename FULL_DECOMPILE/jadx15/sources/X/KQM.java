package X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQM implements InterfaceC0693Ko6 {
    public final /* synthetic */ InterfaceC0693Ko6 A00;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler A01;

    public KQM(InterfaceC0693Ko6 interfaceC0693Ko6, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        this.A00 = interfaceC0693Ko6;
        this.A01 = advancedSafeBrowsingUrlSyncHandler;
    }

    @Override // X.InterfaceC0693Ko6
    public void F2M(boolean z) {
        InterfaceC0693Ko6 interfaceC0693Ko6 = this.A00;
        if (interfaceC0693Ko6 != null) {
            interfaceC0693Ko6.F2M(z);
        }
        if (z) {
            return;
        }
        AdvancedSafeBrowsingUrlSyncHandler.A09(this.A01, 001.A0Q("Failed to update rulesets"), 970327380);
    }
}
