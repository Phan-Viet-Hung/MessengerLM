package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kb9 implements Runnable {
    public static final String __redex_internal_original_name = "RestrictedListFetcher$getRestrictedListViaGraphQL$futureCallback$1$onFailure$1";
    public final /* synthetic */ Throwable A00;
    public final /* synthetic */ fum A01;

    public Kb9(Throwable th, fum fumVar) {
        this.A01 = fumVar;
        this.A00 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke((Object) null, this.A00);
    }
}
