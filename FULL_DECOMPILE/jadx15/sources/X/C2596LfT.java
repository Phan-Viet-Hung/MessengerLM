package X;

/* JADX INFO: renamed from: X.LfT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2596LfT extends 3DF {
    public 1PS A00;
    public C3764LyN A01;

    public static void A02(C2596LfT c2596LfT) {
        C3764LyN c3764LyN = c2596LfT.A01;
        1QV r0 = c3764LyN.A0R;
        if (r0 == null) {
            r0 = 1Jx.newEventTrigger(c2596LfT.A00, c3764LyN, 1670729240);
        }
        C3764LyN c3764LyN2 = c2596LfT.A01;
        c3764LyN2.A0R = r0;
        1QV r1 = c3764LyN2.A0Q;
        if (r1 == null) {
            r1 = 1Jx.newEventTrigger(c2596LfT.A00, c3764LyN2, -1050780906);
        }
        C3764LyN c3764LyN3 = c2596LfT.A01;
        c3764LyN3.A0Q = r1;
        1QV r2 = c3764LyN3.A0S;
        if (r2 == null) {
            r2 = 1Jx.newEventTrigger(c2596LfT.A00, c3764LyN3, 638451776);
        }
        c2596LfT.A01.A0S = r2;
    }

    public /* bridge */ /* synthetic */ 1Jx A22() {
        A02(this);
        A0B();
        return this.A01;
    }
}
