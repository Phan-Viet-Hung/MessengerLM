package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mci.AccountSession;
import com.messenger.mediasendstatenotifier.mdcorereporter.MDCoreMediaSendStateReporterMCFBridgejniDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN2 extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final long A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN2(int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.A00 = i;
        this.A01 = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Wzg wzg;
        switch (this.$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                csz.A0n(accountSession);
                MDCoreMediaSendStateReporterMCFBridgejniDispatcher.MDCoreMediaSendStateReportKickoffNative(accountSession, this.A01, this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                8Rt r3 = (8Rt) obj;
                csz.A0n(r3);
                int i = this.A00;
                long j = this.A01;
                WmW wmW = new WmW(r3);
                wmW.A00 = j;
                wmW.A02 = 19H.A00(65598);
                if (i > 0) {
                    wzg = new Wzg();
                    wzg.A00 = i;
                    wzg.A03 = new double[i];
                    wzg.A04 = new double[i];
                    wzg.A05 = new double[i];
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    wzg = null;
                }
                wmW.A03 = wzg;
                wmW.A01 = Long.MIN_VALUE;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return wmW;
            default:
                ML3 ml3 = (ML3) obj;
                csz.A0q(ml3, 0);
                int i2 = 001.A00(ml3.A03) >= 001.A00(ml3.A02) ? 1 : -1;
                long j2 = this.A01;
                C5013MfM c5013MfM = Yh4.A00;
                Yh4 yh4 = C5013MfM.A02;
                60O r2 = 4xw.A01(new Xz7(yh4, j2, 0L));
                Xz7 xz7 = new Xz7(yh4, j2, 0L);
                int i3 = this.A00;
                ml3.A00 = r2.A00(new 60O(new 4pG((6Zw) null, new 5XL(xz7, new NN3(i2, i3, 3), (Function1) null, false))));
                ml3.A01 = 4xw.A05(new Xz7(yh4, j2, 0L)).A00(new 5jK(new 4pG((6Zw) null, new 5XL(new Xz7(yh4, j2, 0L), new NN3(i2, i3, 4), (Function1) null, false))));
                break;
        }
        return Unit.INSTANCE;
    }
}
