package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N01 implements NT2, InterfaceC7003NbW {
    public final adx A00;
    public final adx A01;
    public final EnumC4247MHw A02;
    public final EnumC4249MHy A03;
    public final 3IL A04;

    public N01(adx adxVar, adx adxVar2, EnumC4247MHw enumC4247MHw, EnumC4249MHy enumC4249MHy, 3IL r5) {
        csz.A0n(adxVar);
        this.A00 = adxVar;
        this.A03 = enumC4249MHy;
        this.A02 = enumC4247MHw;
        this.A04 = r5;
        this.A01 = adxVar2;
    }

    @Override // X.NT2
    public String Atf() {
        return null;
    }

    @Override // X.NT2
    public 1Jx DYd() {
        adx adxVar = this.A00;
        EnumC4249MHy enumC4249MHy = this.A03;
        return new C3375Ls3(adxVar, this.A01, this.A02, enumC4249MHy, this.A04, null);
    }
}
