package X;

import com.facebook.msys.mca.MailboxFeature;

/* JADX INFO: renamed from: X.Kah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0334Kah implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationHelper$triggerErrorLoggingTasks$1";
    public final /* synthetic */ Hr2 A00;
    public final /* synthetic */ boolean A01;

    public RunnableC0334Kah(Hr2 hr2, boolean z) {
        this.A00 = hr2;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Hr2 hr2 = this.A00;
        26A r6 = (26A) 1DJ.A06(hr2.A00, 65583);
        boolean z = this.A01;
        Hqd hqdA00 = Hqd.A00(hr2, 82);
        5He r3 = ((MailboxFeature) r6).mMailboxApiHandleMetaProvider.Amp(0);
        37V r2 = 390.A06(r3);
        int iA00 = 390.A00(hqdA00, r2, "runTamTransportScheduleEphemeralMessageErrorLoggingTaskIfNeeded");
        18k.A1T(18m.A1L(r2, r3, new C0113KRp(r2, r6, iA00, z)), iA00);
    }
}
