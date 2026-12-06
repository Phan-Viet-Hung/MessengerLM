package X;

/* JADX INFO: renamed from: X.KZs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0319KZs implements Runnable {
    public static final String __redex_internal_original_name = "PresenceGqlSubscriptionHandler$refetchAsync$1";
    public final /* synthetic */ 7LI A00;

    public RunnableC0319KZs(7LI r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.A0I();
        } catch (Exception e) {
            0sS.A0H(7Bq.A00(45), "[REFETCH] Async refetch failed", e);
        }
    }
}
