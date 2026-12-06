package X;

import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;

/* JADX INFO: renamed from: X.NBm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6337NBm implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketXmaRefreshEventHandler$refresh$1$1";
    public final /* synthetic */ MsgrArenaLoggingContext A00;
    public final /* synthetic */ MYS A01;
    public final /* synthetic */ C5989Myq A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ 1xf A04;

    public RunnableC6337NBm(MsgrArenaLoggingContext msgrArenaLoggingContext, MYS mys, C5989Myq c5989Myq, Boolean bool, 1xf r5) {
        this.A03 = bool;
        this.A04 = r5;
        this.A02 = c5989Myq;
        this.A00 = msgrArenaLoggingContext;
        this.A01 = mys;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EnumC4226MHb enumC4226MHb;
        Integer num;
        1xf r5 = this.A04;
        C5989Myq c5989Myq = this.A02;
        MsgrArenaLoggingContext msgrArenaLoggingContext = this.A00;
        MYS mys = this.A01;
        if (18n.A1U(this.A03)) {
            enumC4226MHb = EnumC4226MHb.COMPLETED;
            num = null;
        } else {
            enumC4226MHb = EnumC4226MHb.FAILED;
            num = 0Rv.A05;
        }
        C5989Myq.A00(enumC4226MHb, msgrArenaLoggingContext, mys, c5989Myq, num, r5);
    }
}
