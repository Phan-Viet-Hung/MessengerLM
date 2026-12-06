package X;

/* JADX INFO: renamed from: X.LfS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2595LfS extends 3DF {
    public 1PS A00;
    public C3770LyT A01;

    public static void A02(C2595LfS c2595LfS) {
        C3770LyT c3770LyT = c2595LfS.A01;
        1QV r0 = c3770LyT.A0O;
        if (r0 == null) {
            r0 = 1Jx.newEventTrigger(c2595LfS.A00, c3770LyT, 270236861);
        }
        C3770LyT c3770LyT2 = c2595LfS.A01;
        c3770LyT2.A0O = r0;
        1QV r1 = c3770LyT2.A0N;
        if (r1 == null) {
            r1 = 1Jx.newEventTrigger(c2595LfS.A00, c3770LyT2, -1508228149);
        }
        c2595LfS.A01.A0N = r1;
    }

    public /* bridge */ /* synthetic */ 1Jx A22() {
        A02(this);
        A0B();
        return this.A01;
    }
}
