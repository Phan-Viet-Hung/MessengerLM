package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc7 implements Runnable {
    public static final String __redex_internal_original_name = "AcceptRequestArmadilloImplementation$getPaymentsServerRequestResponseListener$1$onObservedStoredProcedureChanged$1$2";
    public final /* synthetic */ dQW A00;
    public final /* synthetic */ St1 A01;
    public final /* synthetic */ Kn2 A02;

    public Kc7(dQW dqw, St1 st1, Kn2 kn2) {
        this.A01 = st1;
        this.A00 = dqw;
        this.A02 = kn2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        St1 st1 = this.A01;
        StO.A00(st1, eiG.A00(this.A00, st1), this.A02);
    }
}
