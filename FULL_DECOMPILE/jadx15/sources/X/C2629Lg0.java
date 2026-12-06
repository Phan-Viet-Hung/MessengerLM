package X;

/* JADX INFO: renamed from: X.Lg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2629Lg0 extends 1NX {
    public C5136Mhb A00;

    public 1Jx render(2Gk r10) {
        csz.A0q(r10, 0);
        r10.A09(-4265738, 0);
        try {
            C5136Mhb c5136Mhb = this.A00;
            int iA00 = AbstractC4939Me9.A00(r10, AbstractC4937Me7.A01(c5136Mhb.A02));
            C4744Maw c4744Maw = c5136Mhb.A03;
            Integer num = c5136Mhb.A05;
            int iA04 = 4HW.A04(c5136Mhb.A04, iA00);
            long j = c5136Mhb.A00;
            return new C3534Lud(c5136Mhb.A01, 1S9.A06(j), c4744Maw, Integer.valueOf(iA04), num, 24);
        } catch (Throwable th) {
            r10.A07();
            throw th;
        }
    }
}
