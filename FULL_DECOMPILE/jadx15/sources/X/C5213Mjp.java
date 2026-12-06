package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;

/* JADX INFO: renamed from: X.Mjp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5213Mjp {
    public long A00;
    public final UserFlowLogger A01;
    public final ImagineCreateParams A02;
    public final 0V3 A03;

    public C5213Mjp(ImagineCreateParams imagineCreateParams) {
        csz.A0n(imagineCreateParams);
        this.A02 = imagineCreateParams;
        0UG r0 = 0Uz.A01(C6567NMp.A08(142));
        this.A03 = r0;
        this.A01 = new UserFlowLoggerImpl((QuickPerformanceLogger) r0.getValue());
    }

    public static final void A00(C5213Mjp c5213Mjp, String str) {
        c5213Mjp.A01.flowMarkPoint(c5213Mjp.A00, str);
    }

    public static final void A01(C5213Mjp c5213Mjp, String str) {
        c5213Mjp.A01.flowEndCancel(c5213Mjp.A00, str);
        c5213Mjp.A00 = 0L;
    }
}
