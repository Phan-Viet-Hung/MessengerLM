package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY1 implements 655 {
    public final int $t;
    public final long A00;
    public final Object A01;

    public KY1(Object obj, long j, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    public void Edf(Throwable th) {
        if (this.$t == 0) {
            csz.A0q(th, 0);
            ((K5y) this.A01).A0N = false;
        } else {
            csz.A0n(th);
            7Bs.A0W(((GfD) this.A01).A05).flowEndFail(this.A00, "Failed to update IP address protection setting", (String) null);
            0sS.A0H(Fv2.A00(141), "Failed to update IP address protection setting", th);
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.$t != 0) {
            7Bs.A0W(((GfD) this.A01).A05).flowEndSuccess(this.A00);
            return;
        }
        Ino ino = (Ino) obj;
        csz.A0n(ino);
        K5y k5y = (K5y) this.A01;
        k5y.A0N = ino.A01;
        k5y.A0K = String.valueOf(ino.A00);
        K5y.A05(k5y, this.A00);
    }
}
