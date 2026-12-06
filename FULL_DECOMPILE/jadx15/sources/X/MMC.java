package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMC {
    public long A00;
    public MIX A01;
    public Object A02;
    public fum A03;
    public 5zU A04;
    public 5Oq A05;

    public final 5Oq A00() {
        5Jf r0;
        synchronized (this.A02) {
            r0 = this.A05;
            if (r0 == null || (this.A01 instanceof M2g)) {
                this.A01 = null;
                5zU r3 = this.A04;
                r0 = 1G9.A01(0Rv.A01, 1Eu.A00, L8I.A0R(this, null, 53), r3);
                this.A05 = r0;
            }
        }
        r0.start();
        return r0;
    }
}
