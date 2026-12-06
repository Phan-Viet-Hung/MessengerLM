package X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQN implements InterfaceC0693Ko6 {
    public final /* synthetic */ JLZ A00;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler A01;
    public final /* synthetic */ InterfaceC0694Ko7 A02;
    public final /* synthetic */ String A03;

    public KQN(JLZ jlz, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, InterfaceC0694Ko7 interfaceC0694Ko7, String str) {
        this.A01 = advancedSafeBrowsingUrlSyncHandler;
        this.A03 = str;
        this.A02 = interfaceC0694Ko7;
        this.A00 = jlz;
    }

    @Override // X.InterfaceC0693Ko6
    public void F2M(boolean z) {
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.A01;
        if (!z) {
            AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, this.A02, "Failed to update TEE DB for outdated rulesets");
            return;
        }
        String str = this.A03;
        AdvancedSafeBrowsingUrlSyncHandler.A03(this.A00, advancedSafeBrowsingUrlSyncHandler, this.A02, str);
    }
}
