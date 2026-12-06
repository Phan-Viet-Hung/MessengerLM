package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NA4 implements Runnable {
    public static final String __redex_internal_original_name = "MuseTabFragment$threadSourceObserver$1$1";
    public final /* synthetic */ C2398LbL A00;
    public final /* synthetic */ C1796LFo A01;

    public NA4(C2398LbL c2398LbL, C1796LFo c1796LFo) {
        this.A01 = c1796LFo;
        this.A00 = c2398LbL;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        C1796LFo c1796LFo = this.A01;
        C2398LbL c2398LbL = this.A00;
        if (c2398LbL.equals(c1796LFo.A02)) {
            return;
        }
        c1796LFo.A02 = c2398LbL;
        c1796LFo.A00 = c2398LbL.A00;
        C1796LFo.A01(c1796LFo);
    }
}
