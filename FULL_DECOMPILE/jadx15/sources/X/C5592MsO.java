package X;

/* JADX INFO: renamed from: X.MsO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5592MsO implements NS4 {
    public ady A00;
    public EnumC4108MCc A01;

    @Override // X.NS4
    public MWK E9D(1PS r3, boolean z) {
        C1841LHt c1841LHt = new C1841LHt(r3);
        c1841LHt.A0V(this.A00);
        ME5 me5 = this.A01.jdfsStyle;
        csz.A0n(me5);
        c1841LHt.A00 = me5;
        c1841LHt.A08 = z;
        c1841LHt.A01 = z;
        return new MWK(c1841LHt);
    }
}
