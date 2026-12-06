package X;

import com.facebook.messaging.communitymessaging.model.Community;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaO implements Runnable {
    public static final String __redex_internal_original_name = "OpFetchCommunityBuilder$callbackOrNull$1$onSuccess$$inlined$onMainThread$1";
    public final /* synthetic */ Community A00;
    public final /* synthetic */ InterfaceC0646KnL A01;

    public KaO(Community community, InterfaceC0646KnL interfaceC0646KnL) {
        this.A01 = interfaceC0646KnL;
        this.A00 = community;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.F28(this.A00);
    }
}
