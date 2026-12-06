package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8Q implements Runnable {
    public static final String __redex_internal_original_name = "CloseFriendsFeedSingleTapGate$confirmPendingSingleTap$1";
    public final /* synthetic */ C5306Mm3 A00;

    public N8Q(C5306Mm3 c5306Mm3) {
        this.A00 = c5306Mm3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5306Mm3 c5306Mm3 = this.A00;
        Long l = c5306Mm3.A07;
        if (l != null) {
            C5306Mm3.A01(c5306Mm3, l.longValue());
        }
    }
}
