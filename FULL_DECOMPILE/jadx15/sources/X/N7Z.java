package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N7Z implements InterfaceC7005Nba {
    public float A00;
    public InterfaceC7005Nba A01;
    public java.util.Map A02;

    @Override // X.NTY
    public /* bridge */ /* synthetic */ int AYS(Object obj, boolean z) {
        csz.A0n(obj);
        return this.A01.AYS(obj, z);
    }

    @Override // X.NTY
    public /* bridge */ /* synthetic */ float Aal(Object obj) {
        csz.A0n(obj);
        return this.A01.Aal(obj);
    }

    @Override // X.InterfaceC7005Nba
    public long Ajq(Integer num) {
        return this.A01.Ajq(num);
    }

    @Override // X.NTY
    public /* bridge */ /* synthetic */ boolean Aqe(Object obj) {
        csz.A0n(obj);
        return this.A01.Aqe(obj);
    }

    @Override // X.InterfaceC7005Nba
    public float FHp(MCQ mcq, boolean z) {
        csz.A0n(mcq);
        return this.A01.FHp(mcq, z);
    }

    @Override // X.NTY
    public /* bridge */ /* synthetic */ float FuR(Object obj) {
        csz.A0n(obj);
        return this.A01.FuR(obj);
    }

    @Override // X.NTY
    public /* bridge */ /* synthetic */ float FvB(Object obj) {
        csz.A0n(obj);
        return this.A01.FvB(obj);
    }

    @Override // X.NTY
    public /* bridge */ /* synthetic */ 2RE G1M(Object obj) {
        csz.A0n(obj);
        Object obj2 = this.A02.get(obj);
        InterfaceC7005Nba interfaceC7005Nba = this.A01;
        2RE r0 = interfaceC7005Nba.G1M(obj);
        if (obj2 == null) {
            return r0;
        }
        2RE r1 = interfaceC7005Nba.G1M(obj2);
        Object obj3 = r0.A04;
        float f = r1.A00;
        float f2 = this.A00;
        Integer num = r1.A03;
        float f3 = r1.A01 / f2;
        return new 2RE(r1.A02, num, obj3, f / f2, f3);
    }
}
