package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaS implements Runnable {
    public static final String __redex_internal_original_name = "DirectShareSendReporter$pushSentChat$1";
    public final /* synthetic */ K0p A00;
    public final /* synthetic */ JQA A01;

    public KaS(K0p k0p, JQA jqa) {
        this.A00 = k0p;
        this.A01 = jqa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((8Bb) this.A00.A03.DRE()).A0B.remove(this.A01.A02);
    }
}
