package X;

/* JADX INFO: renamed from: X.Lph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3229Lph extends 1NX {
    public final 1Rt A00;
    public final boolean A01;

    public C3229Lph(1Rt r1, boolean z) {
        this.A01 = z;
        this.A00 = r1;
    }

    public 1Jx render(2Gk r4) {
        if (!this.A01) {
            return null;
        }
        1Rt r2 = 20Y.A0d(20Y.A0S(Fv4.A0S(1Rt.A02, 2J6.A0E()), "close_friends_active_now_dot"), true);
        AU4 au4 = AU3.A00;
        1Rt r1 = 20Y.A0G(Fv6.A0U(r2, 2J6.A08()), -12404950);
        1Rt r0 = this.A00;
        if (r0 != null) {
            r1 = r1.A00(r0);
        }
        return Fv7.A0d(r1, 001.A0z());
    }
}
