package X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* JADX INFO: renamed from: X.MbP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4772MbP {
    public long A00;
    public final 0MK A02 = 18v.A00(163949);
    public String A01 = "";

    public final void A00(String str) {
        ((UserFlowLogger) 18k.A0n(this.A02)).flowMarkPoint(this.A00, str);
        ((UserFlowLogger) 18k.A0n(this.A02)).flowEndSuccess(this.A00);
        this.A00 = 0L;
    }

    public final void A01(String str) {
        ((UserFlowLogger) 18k.A0n(this.A02)).flowEndFail(this.A00, "optin_flow_failed", str);
        this.A00 = 0L;
    }

    public final void A02(String str) {
        ((UserFlowLogger) 18k.A0n(this.A02)).flowMarkPoint(this.A00, str);
    }
}
