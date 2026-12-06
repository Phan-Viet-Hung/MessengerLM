package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kb7 implements Runnable {
    public static final String __redex_internal_original_name = "BlockedPeopleFetcher$fetchBlockedMessengerContactsPage$futureCallback$1$onFailure$1";
    public final /* synthetic */ JtD A00;
    public final /* synthetic */ Throwable A01;

    public Kb7(JtD jtD, Throwable th) {
        this.A00 = jtD;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A01(this.A01);
    }
}
