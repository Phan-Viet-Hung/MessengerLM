package X;

/* JADX INFO: renamed from: X.KZi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0309KZi implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSettingsLiveData$publishLoaderData$1";
    public final /* synthetic */ HtJ A00;

    public RunnableC0309KZi(HtJ htJ) {
        this.A00 = htJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        0Li r1;
        boolean zA0q;
        HtJ htJ = this.A00;
        synchronized (htJ) {
            htJ.A0b = false;
            r1 = htJ.A0X;
            htJ.A0X = null;
        }
        if (r1 == null || !htJ.hasActiveObservers()) {
            return;
        }
        Jrb jrb = htJ.A0P;
        int iA00 = 001.A00(r1.first);
        HqM hqMA01 = HqM.A01(r1, htJ, 99);
        synchronized (jrb) {
            zA0q = 002.A0q(iA00, jrb.A00);
        }
        if (zA0q) {
            hqMA01.invoke();
        }
    }
}
