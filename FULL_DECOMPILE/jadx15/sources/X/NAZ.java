package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAZ implements Runnable {
    public static final String __redex_internal_original_name = "StatusComposerFragment$scheduleCloseFriendsPickerLaunchAfterImeSettles$launch$1";
    public final /* synthetic */ MLB A00;
    public final /* synthetic */ C1791LFi A01;

    public NAZ(MLB mlb, C1791LFi c1791LFi) {
        this.A01 = c1791LFi;
        this.A00 = mlb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1791LFi c1791LFi = this.A01;
        CallerContext callerContext = C1791LFi.A0x;
        MLB mlb = c1791LFi.A0o.A02;
        MLB mlb2 = this.A00;
        if (mlb == mlb2) {
            mlb2.A00 = null;
            C1791LFi.A0V(c1791LFi);
        }
    }
}
