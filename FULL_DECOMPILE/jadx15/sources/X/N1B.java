package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1B implements NTW {
    public final /* synthetic */ C5158Mhx A00;
    public final /* synthetic */ LC8 A01;

    public N1B(C5158Mhx c5158Mhx, LC8 lc8) {
        this.A00 = c5158Mhx;
        this.A01 = lc8;
    }

    @Override // X.NTW
    public void EfM(EnumC4099MBt enumC4099MBt) {
        csz.A0n(enumC4099MBt);
        LC8 lc8 = this.A01;
        if (this.A00.A06) {
            iTx.A05(lc8.A01, lc8.A06, C1664L9f.A03(enumC4099MBt, lc8, 167));
        } else {
            lc8.post(new N9P(lc8));
            lc8.A0C.invoke(enumC4099MBt);
        }
    }

    @Override // X.NTW
    public void FFY() {
        LC8 lc8 = this.A01;
        lc8.A0F = true;
        lc8.A09.invoke();
    }

    @Override // X.NTW
    public void FFp() {
        if (this.A00.A04) {
            LC8.A05(this.A01);
        }
    }

    @Override // X.NTW
    public void FFq(int i, int i2) {
        Dhg.A1N(Integer.valueOf(i), this.A01.A0E, i2);
    }

    @Override // X.NTW
    public void FG5() {
        this.A01.A0A.invoke();
    }
}
