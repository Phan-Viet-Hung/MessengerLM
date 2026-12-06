package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kb0 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadDetailsTTRCSessionFactory$prepare$expire$1";
    public final /* synthetic */ hTE A00;
    public final /* synthetic */ 0Li A01;

    public Kb0(hTE hte, 0Li r2) {
        this.A00 = hte;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A01.remove(this.A01);
    }
}
