package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBL implements Runnable {
    public static final String __redex_internal_original_name = "TypewriterCaptionsComponent$startTimestampChain$fallback$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ MQ3 A01;
    public final /* synthetic */ C3639LwL A02;

    public NBL(MQ3 mq3, C3639LwL c3639LwL, int i) {
        this.A01 = mq3;
        this.A00 = i;
        this.A02 = c3639LwL;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MQ3 mq3 = this.A01;
        mq3.A04.A00();
        if (Fv3.A0u(mq3.A01) == null) {
            C3639LwL.A0D(mq3, this.A02, (String) Fv3.A0u(mq3.A07), (List) Fv3.A0u(mq3.A08), this.A00, true);
            C3639LwL.A0B(mq3);
        }
    }
}
