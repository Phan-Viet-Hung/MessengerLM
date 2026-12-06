package X;

import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* JADX INFO: renamed from: X.MgY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5076MgY {
    public long A00;
    public final 0MK A01 = 18v.A00(163949);

    public static final UserFlowLogger A00(C5076MgY c5076MgY) {
        return (UserFlowLogger) 18k.A0n(c5076MgY.A01);
    }

    public final void A01(String str) {
        if (this.A00 != 0) {
            A00(this).flowMarkPoint(this.A00, "cancelled_new_flow_started");
            A00(this).flowEndCancel(this.A00, 18j.A00(30));
        }
        this.A00 = A00(this).generateNewFlowId(238956515);
        A00(this).flowStart(this.A00, new UserFlowConfig("flex_autoflex_transition", true));
        A00(this).flowAnnotate(this.A00, "carrier_id", str);
    }
}
