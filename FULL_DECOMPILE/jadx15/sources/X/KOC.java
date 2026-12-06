package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOC implements InterfaceC0675Kno {
    public final /* synthetic */ InterfaceC0675Kno A00;
    public final /* synthetic */ Runnable A01;

    public KOC(InterfaceC0675Kno interfaceC0675Kno, Runnable runnable) {
        this.A00 = interfaceC0675Kno;
        this.A01 = runnable;
    }

    @Override // X.InterfaceC0675Kno
    public final void FGn(String str) {
        csz.A0n(str);
        this.A00.FGn(str);
        this.A01.run();
    }
}
