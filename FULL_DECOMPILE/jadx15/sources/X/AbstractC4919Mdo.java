package X;

import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.state.gen.State;

/* JADX INFO: renamed from: X.Mdo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4919Mdo {
    public static final void A00() {
        String str;
        Db7 db7;
        CallApi callApiB09;
        37n r0 = 4IE.A00();
        if (r0 == null || (str = r0.A03) == null || (db7 = (Db7) BZF.A01.invoke(str)) == null || (callApiB09 = db7.B09()) == null) {
            return;
        }
        callApiB09.end(1, "clicked_dialog_to_end_ongoing_call_to_start_ai_bot_voice_call", true);
    }

    public static final boolean A01() {
        int i;
        0I6 r2;
        37n r5 = 4IE.A00();
        if (r5 != null) {
            State state = (State) ((4IG) r5.getState()).A00(State.class);
            if (state != null && (((i = state.callState) == 0 || i == 4) && (r2 = ((0KC) 190.A03(164712)).AT6("Stale call found in the active call store", 337326474)) != null)) {
                r2.ABL("call_state", state.callState);
                r2.report();
            }
            Object objA00 = ((4IG) r5.getState()).A00(MSM.class);
            if (objA00 == null) {
                objA00 = C3882M1p.A00;
            }
            if (objA00.equals(C3882M1p.A00) && state != null && state.callState == 2 && state.isActive) {
                return true;
            }
        }
        return false;
    }
}
