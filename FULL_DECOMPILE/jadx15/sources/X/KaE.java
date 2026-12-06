package X;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaE implements Runnable {
    public static final String __redex_internal_original_name = "CommunityTabIntentHandlerDelegate$fetchCommunityFromServer$2";
    public final /* synthetic */ InterfaceC0644KnJ A00;
    public final /* synthetic */ AtomicBoolean A01;

    public KaE(InterfaceC0644KnJ interfaceC0644KnJ, AtomicBoolean atomicBoolean) {
        this.A01 = atomicBoolean;
        this.A00 = interfaceC0644KnJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (18m.A1Z(this.A01)) {
            this.A00.F28(null);
        }
    }
}
