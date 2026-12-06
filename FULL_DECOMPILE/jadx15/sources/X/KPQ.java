package X;

import com.facebook.messaging.business.plugins.marketingmessaging.byosthreadbanner.BYOSTopComposerThreadBannerImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPQ implements Hlt {
    public final /* synthetic */ BYOSTopComposerThreadBannerImplementation A00;
    public final /* synthetic */ InterfaceC0807Kpx A01;
    public final /* synthetic */ String A02;

    public KPQ(BYOSTopComposerThreadBannerImplementation bYOSTopComposerThreadBannerImplementation, InterfaceC0807Kpx interfaceC0807Kpx, String str) {
        this.A00 = bYOSTopComposerThreadBannerImplementation;
        this.A01 = interfaceC0807Kpx;
        this.A02 = str;
    }

    public void onDismiss() {
        BYOSTopComposerThreadBannerImplementation.A00(this.A00, this.A01, this.A02);
    }
}
