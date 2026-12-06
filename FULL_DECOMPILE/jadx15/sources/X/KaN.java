package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaN implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingJoinChannelHandler$joinChannel$4";
    public final /* synthetic */ K5A A00;
    public final /* synthetic */ JS9 A01;

    public KaN(K5A k5a, JS9 js9) {
        this.A00 = k5a;
        this.A01 = js9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K5A k5a = this.A00;
        JS9 js9 = this.A01;
        synchronized (js9) {
            if (!js9.A05) {
                js9.A05 = true;
                if (!js9.A06) {
                    String str = js9.A04;
                    HqC.A0I(k5a.A05).A0A(HqT.A01(js9, k5a, 56), Long.parseLong(str));
                }
            }
        }
    }
}
