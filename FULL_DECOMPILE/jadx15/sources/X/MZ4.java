package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZ4 {
    public boolean A00(0YG r9, FbUserSession fbUserSession, MsgrArenaLoggingContext msgrArenaLoggingContext, ThreadKey threadKey, String str, String str2) {
        csz.A0n(r9);
        csz.A0h(msgrArenaLoggingContext);
        csz.A0q(fbUserSession, 5);
        NIV niv = NIV.A00;
        boolean z = false;
        if (str.length() != 0 && 08o.A01(r9)) {
            try {
                ViewerContext viewerContextA02 = 1DX.A02(fbUserSession);
                09m r3 = (09m) niv.invoke();
                r3.setArguments(08y.A00(new 02y[]{02y.A00("ArenaMarketBottomSheetFragment.arg_market_id", str), 02y.A00("ArenaMarketBottomSheetFragment.arg_thread_key", threadKey), 02y.A00("ArenaMarketBottomSheetFragment.arg_share_message_id", str2), 02y.A00("ArenaMarketBottomSheetFragment.arg_logging_context", msgrArenaLoggingContext), 02y.A00(000.A00(7), viewerContextA02)}));
                try {
                    r3.A1H(r9, "ArenaMarketBottomSheetFragment");
                    z = true;
                    return true;
                } catch (IllegalStateException e) {
                    if (r3.isAdded()) {
                        throw e;
                    }
                }
            } catch (NullPointerException unused) {
                return false;
            }
        }
        return z;
    }
}
