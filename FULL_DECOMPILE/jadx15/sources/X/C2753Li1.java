package X;

/* JADX INFO: renamed from: X.Li1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2753Li1 extends 1NX {
    public 1Rt A00;
    public 7u1 A01;
    public 7tg A02;

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        r5.A09(1098406903, 0);
        try {
            2Vu r2 = Fv5.A0H(r5, C1629L7w.A03(this, 46));
            r5.A09(1098406904, 0);
            C6569NMr.A04(r5, r2, this, new Object[]{this.A02}, 61);
            if (Fv8.A1W(r5, r2)) {
                return Fv8.A0a(this.A00.A00(AbstractC1601L6u.A0W(Fv8.A0P(1Rt.A02, 56.0f), r5, 2132607053)), false);
            }
            return null;
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
