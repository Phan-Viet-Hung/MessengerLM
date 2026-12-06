package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOF implements InterfaceC0677Knq {
    public final /* synthetic */ I18 A00;

    public KOF(I18 i18) {
        this.A00 = i18;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0677Knq
    public final void G4Y() throws 0S4 {
        I18 i18 = this.A00;
        1Cz r1 = i18.A03;
        if (r1 == null) {
            csz.A0x("androidThreadUtil");
            throw 0S4.createAndThrow();
        }
        r1.A05(new RunnableC0305KZe(i18));
    }
}
