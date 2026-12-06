package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBV implements Runnable {
    public static final String __redex_internal_original_name = "AudioMessageStatusBarComponent$render$updateUiRunnable$1";
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ C3394LsM A03;

    public NBV(2Vu r1, 2Vu r2, 2Vu r3, C3394LsM c3394LsM) {
        this.A03 = c3394LsM;
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        02k.A05(".run", -1443519831);
        try {
            C3394LsM c3394LsM = this.A03;
            ekA eka = c3394LsM.A02.A02;
            if (eka != null) {
                z = eka.A0F() ? false : true;
            }
            Fv4.A1H(this.A00, z);
            if (z) {
                this.A02.A02(C3394LsM.A03(c3394LsM));
                2Vu r3 = this.A01;
                8C4 r1 = c3394LsM.A02;
                ekA ekaA02 = r1.A02();
                int iA04 = ekaA02 != null ? ekaA02.A04() : 1;
                ekA ekaA03 = r1.A02();
                AbstractC1600L6t.A1U(r3, iA04 == 0 ? 0.0f : (ekaA03 != null ? ekaA03.A05() : 0) / iA04);
            }
            c3394LsM.A00.postDelayed(this, 25L);
            int i = 160302874;
        } finally {
            02k.A00(2093144477);
        }
    }
}
