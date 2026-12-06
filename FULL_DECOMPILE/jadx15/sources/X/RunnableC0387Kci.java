package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* JADX INFO: renamed from: X.Kci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0387Kci implements Runnable {
    public static final String __redex_internal_original_name = "ActiveStatusUnpauseScheduleHelper$scheduleTurningOffPauseAttempt$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ 7Nd A04;

    public RunnableC0387Kci(FbUserSession fbUserSession, 7Nd r2, int i, long j, long j2) {
        this.A04 = r2;
        this.A03 = fbUserSession;
        this.A02 = j;
        this.A01 = j2;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSessionImpl fbUserSessionImpl;
        1WX r4;
        K4y k4y;
        long j;
        long j2;
        int i;
        int i2;
        7Nd r3 = this.A04;
        if (19I.A0F(r3.A06) != 0ry.A05) {
            7LJ r0 = (7LJ) 19I.A0F(r3.A04);
            fbUserSessionImpl = this.A03;
            if (!r0.A05(fbUserSessionImpl)) {
                7Nd.A00(r3).A0F(true);
                if (((1nU) 19I.A0F(r3.A03)).A04()) {
                    ((K4y) 19I.A0F(r3.A05)).A05(fbUserSessionImpl, new KlQ(1, this.A02, fbUserSessionImpl, r3), true);
                    return;
                } else {
                    7Nd.A00(r3).A07(fbUserSessionImpl);
                    return;
                }
            }
            r4 = 1WX.A00(fbUserSessionImpl.A00);
            k4y = (K4y) 19I.A0F(r3.A05);
            j = this.A02;
            j2 = this.A01;
            i = this.A00;
            i2 = 0;
        } else {
            fbUserSessionImpl = this.A03;
            r4 = 1WX.A00(fbUserSessionImpl.A00);
            k4y = (K4y) 19I.A0F(r3.A05);
            j = this.A02;
            j2 = this.A01;
            i = this.A00;
            i2 = 1;
        }
        k4y.A04(fbUserSessionImpl, new C0585Klc(fbUserSessionImpl, r3, r4, i, i2, j, j2), j);
    }
}
