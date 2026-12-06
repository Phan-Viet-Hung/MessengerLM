package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGS extends LH3 {
    public iLA A00;
    public LI5 A01;
    public LI6 A02;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0n(c4439MPo);
        LGM lgmA0C = AbstractC5347Mmr.A0C(super.A02);
        lgmA0C.A07 = EnumC4090MBk.LEVEL_3;
        LI5 li5 = this.A01;
        if (li5 != null) {
            lgmA0C.A09 = new LI8(li5);
        }
        LI6 li6 = this.A02;
        if (li6 != null) {
            lgmA0C.A0A = new LI9(li6);
        }
        iLA ila = this.A00;
        if (ila == null) {
            throw 001.A0P();
        }
        ((AbstractC1830LGw) lgmA0C).A01 = new MWK(ila.A00);
        lgmA0C.A0B = null;
        ((AbstractC1830LGw) lgmA0C).A00 = (int) c4439MPo.A04.A03(5vf.A0X);
        return lgmA0C.ASx(c4439MPo);
    }
}
