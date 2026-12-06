package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDZ implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        C1876LJd c1876LJd;
        L76 l76A05;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -784704510 || (l76A05 = (c1876LJd = new C1876LJd(lm3.A00)).A05(C1874LJb.class, "header")) == null) {
            return null;
        }
        C1873LJa c1873LJa = new C1873LJa(l76A05.A00);
        C5238MkJ c5238MkJ = C5238MkJ.A00;
        N6B n6bA01 = c5238MkJ.A01(c1873LJa);
        L76 l76A06 = c1876LJd.A05(C1875LJc.class, "subtitle");
        N6B n6bA02 = l76A06 != null ? c5238MkJ.A01(new C1873LJa(l76A06.A00)) : null;
        QJa qJa = QJa.A00;
        N5Z n5z = new N5Z();
        n5z.A00 = n6bA01;
        n5z.A01 = n6bA02;
        n5z.A02 = qJa;
        n5z.A03 = qJa;
        return C5307Mm5.A03(n5z);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return ((interfaceC6732NTa instanceof N5Z) || (interfaceC6732NTa instanceof N61)) ? 300 : null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        InterfaceC6732NTa interfaceC6732NTaA01 = C5307Mm5.A01(c4797Mbo);
        if ((interfaceC6732NTaA01 instanceof N5Z) || (interfaceC6732NTaA01 instanceof N61)) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
