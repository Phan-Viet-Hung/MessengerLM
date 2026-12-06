package X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQL implements InterfaceC0693Ko6 {
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler A00;

    public KQL(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        this.A00 = advancedSafeBrowsingUrlSyncHandler;
    }

    @Override // X.InterfaceC0693Ko6
    public void F2M(boolean z) {
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.A00;
        7Yc r1 = advancedSafeBrowsingUrlSyncHandler.A05;
        r1.A02("ruleset_processing_succeeded", z ? 1 : 0);
        r1.A01("end_processing_ruleset");
        r1.A04(z);
        if (z) {
            return;
        }
        AdvancedSafeBrowsingUrlSyncHandler.A09(advancedSafeBrowsingUrlSyncHandler, 001.A0Q("Failed to update rulesets"), 970334098);
    }
}
