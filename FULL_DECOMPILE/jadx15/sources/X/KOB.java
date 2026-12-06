package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOB implements InterfaceC0675Kno {
    public final /* synthetic */ I1N A00;

    public KOB(I1N i1n) {
        this.A00 = i1n;
    }

    @Override // X.InterfaceC0675Kno
    public void FGn(String str) {
        csz.A0n(str);
        I1N i1n = this.A00;
        19I.A0H(i1n.A05);
        0K2 r2 = 18l.A0G(i1n.A01).A5Z(Nc0.A00(38));
        if (r2.isSampled()) {
            HqD.A1B(r2, "event", "item_impression", str);
        }
    }
}
