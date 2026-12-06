package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Myi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5981Myi implements Hm9 {
    public FbUserSession A00;
    public 19I A01;
    public ThreadKey A02;
    public MZ4 A03;
    public 5Os A04;

    public void Dis(Context context, Bwn bwn) {
        0YG r2;
        csz.A0o(bwn);
        if (bwn instanceof C2550LeZ) {
            long j = ((C2550LeZ) bwn).A00;
            if (j > 0) {
                ThreadKey threadKey = this.A02;
                if (!threadKey.A1r() || threadKey.A12() <= 0 || (r2 = this.A04.EHM()) == null) {
                    return;
                }
                MsgrArenaLoggingContext msgrArenaLoggingContext = new MsgrArenaLoggingContext(MHG.ADMIN_MESSAGE, String.valueOf(j));
                MMS mms = (MMS) 19I.A0F(this.A01);
                EnumC4211MGe enumC4211MGe = EnumC4211MGe.A04;
                L7M l7mA00 = L7M.A00(bwn, this, msgrArenaLoggingContext, r2, 23);
                4NT r13 = 4NS.A0N();
                String str = mms.A01;
                if (!18m.A1b(l7mA00) || csz.areEqual(mms.A01, str)) {
                    return;
                }
                mms.A01(null, MHW.MSGR_THREAD, msgrArenaLoggingContext, enumC4211MGe, 0Rv.A00, null, null, null, null, r13);
            }
        }
    }
}
