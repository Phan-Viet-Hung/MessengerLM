package X;

import com.facebook.fxcal.upsell.common.FxFbAppBackgroundedNativeAuthLoggingUtil;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbM implements Runnable {
    public static final String __redex_internal_original_name = "FxFbAppBackgroundedNativeAuthLoggingUtil$coldStartInit$1";
    public final /* synthetic */ FxFbAppBackgroundedNativeAuthLoggingUtil A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ 19I A02;

    public KbM(FxFbAppBackgroundedNativeAuthLoggingUtil fxFbAppBackgroundedNativeAuthLoggingUtil, 19I r2, 19I r3) {
        this.A00 = fxFbAppBackgroundedNativeAuthLoggingUtil;
        this.A02 = r2;
        this.A01 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Rr1) 19I.A0F(this.A02)).A06(19I.A02(this.A01), this.A00.A00);
    }
}
