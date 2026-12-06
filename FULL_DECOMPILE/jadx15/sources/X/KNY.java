package X;

import com.facebook.messaging.rtc.plugins.threadsettings.calloptions.RtcCallOptionsActionButton;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNY implements InterfaceC0748Koz {
    public final /* synthetic */ RtcCallOptionsActionButton A00;

    public KNY(RtcCallOptionsActionButton rtcCallOptionsActionButton) {
        this.A00 = rtcCallOptionsActionButton;
    }

    @Override // X.InterfaceC0748Koz
    public void EOd() {
        this.A00.A01(false);
    }

    @Override // X.InterfaceC0748Koz
    public void FFG() {
        this.A00.A01(true);
    }
}
