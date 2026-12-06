package X;

/* JADX INFO: renamed from: X.LhV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2721LhV extends 1NX {
    public InterfaceC6716NSk A00;
    public Fuk A01;

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        r6.A09(914871565, 0);
        try {
            C5341Mml c5341Mml = (C5341Mml) 4a9.A01(r6, this.A01);
            r6.A07();
            r6.A09(914871566, 0);
            2mc.A01(r6, C6612NOj.A03(c5341Mml, 99), new Object[]{c5341Mml});
            r6.A07();
            if (c5341Mml.A0L) {
                return new C3248Lq0(c5341Mml.A05, C6571NMt.A02(r6, c5341Mml, this, 139));
            }
            return c5341Mml.A0H != null ? Fv8.A0a(2H1.A0C(Fv3.A0T(), 2J6.A0c(72.0f)), false) : AbstractC1600L6t.A0P();
        } catch (Throwable th) {
            r6.A07();
            throw th;
        }
    }
}
