package X;

import android.app.Activity;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.NAq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6315NAq implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFlexController$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 7PK A01;

    public RunnableC6315NAq(FbUserSession fbUserSession, 7PK r2) {
        this.A00 = fbUserSession;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        0Jy r7;
        Activity activityA0K;
        7PK r6 = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (!((1nS) r6.A03.get()).A08(18j.A00(380)) || (activityA0K = 7Bt.A0K((r7 = r6.A01))) == null || ((4G3) r6.A06.get()).Fs4(fbUserSession)) {
            return;
        }
        1QU r8 = (1QU) 190.A03(164910);
        0Jy r3 = r6.A02;
        if (18k.A0d(r3).BA7(r8.A02(), false) || 18m.A06(18k.A0d(r3), 18m.A0L(r8.A0J)) <= 18m.A08(r6.A00)) {
            5jn r11 = 18n.A0E(r3);
            r11.FOv(18m.A0L(((1QU) 190.A03(164910)).A0J), 18m.A08(r6.A00) + (18k.A0J(1B2.A09(), 36591978905207181L) * 60000));
            r11.commit();
            7Br.A0L(r7).A0Y((4Gd) null, 18j.A00(29));
            if (18k.A1Y(1B2.A09(), 36310503927317394L)) {
                r7.get();
            }
            try {
                ((Handler) r6.A04.get()).post(new RunnableC6334NBj(activityA0K, fbUserSession, new C5704MuC(r6), r6));
            } catch (RuntimeException | Exception e) {
                e.toString();
            }
        }
    }
}
