package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOP implements NSJ {
    public final /* synthetic */ I0l A00;

    public KOP(I0l i0l) {
        this.A00 = i0l;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NSJ
    public void ES3(String str) throws 0S4 {
        I0l i0l = this.A00;
        int i = I0l.A0h;
        if (!str.equals(i0l.A0C)) {
            KBP kbp = i0l.A04;
            if (kbp == null) {
                csz.A0x("viewDataModel");
                throw 0S4.createAndThrow();
            }
            if (kbp.A0v) {
                Hvm hvm = (Hvm) i0l.A0X.getValue();
                ((2Ec) 18k.A0n(hvm.A04)).A00(hvm.A01, 001.A0M());
            }
        }
        i0l.A0C = str;
    }
}
