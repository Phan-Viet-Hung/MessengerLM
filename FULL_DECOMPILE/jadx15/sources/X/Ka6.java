package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka6 implements Runnable {
    public static final String __redex_internal_original_name = "RtcBusinessCallingNuxEventHandler$onInboxVisible$task$1";
    public final /* synthetic */ KWY A00;
    public final /* synthetic */ JTh A01;

    public Ka6(KWY kwy, JTh jTh) {
        this.A01 = jTh;
        this.A00 = kwy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00(this.A00.A00, "business_calling_nux");
    }
}
