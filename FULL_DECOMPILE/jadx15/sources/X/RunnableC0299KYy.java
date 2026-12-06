package X;

/* JADX INFO: renamed from: X.KYy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0299KYy implements Runnable {
    public static final String __redex_internal_original_name = "CrossAppSavesViewModel$refreshLinkageCache$1$1";
    public final /* synthetic */ Hw2 A00;

    public RunnableC0299KYy(Hw2 hw2) {
        this.A00 = hw2;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0033  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Hw2 hw2 = this.A00;
        JmV jmV = (JmV) 19I.A0F(hw2.A01);
        if (18k.A1W(1Dr.A0A, (5yS) jmV.A03.DRE(), 72342689672278013L)) {
            z = ((5dX) 19I.A0F(jmV.A01)).A02(JmV.A04, "fb_fx_growth_upsell_linking_cache") ? false : true;
        }
        hw2.A0K = z;
        if (hw2.A0G) {
            Hw2.A00(hw2);
        }
    }
}
