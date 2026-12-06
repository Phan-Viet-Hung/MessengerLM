package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaR implements Runnable {
    public static final String __redex_internal_original_name = "OpenMsysSharedMediaResource$scheduleTimeout$backstop$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ J0p A01;

    public KaR(J0p j0p, int i) {
        this.A01 = j0p;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J0p j0p = this.A01;
        int i = this.A00;
        if (J0p.A06(j0p, i)) {
            0sS.A0F("OpenMsysSharedMedia", "Timed out loading Open shared media from MSYS");
            J0p.A04(j0p, "Timed out loading Open shared media from MSYS", i);
        }
    }
}
