package X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.marketingmessages.plugins.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* JADX INFO: renamed from: X.KVm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0212KVm implements InterfaceC0705KoI {
    public final /* synthetic */ InterstitialTrigger A00;
    public final /* synthetic */ JZN A01;
    public final /* synthetic */ MarketingMessageOptInThreadViewOnDemandBannerImplementation A02;
    public final /* synthetic */ InterfaceC0807Kpx A03;
    public final /* synthetic */ String A04;

    public C0212KVm(InterstitialTrigger interstitialTrigger, JZN jzn, MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation, InterfaceC0807Kpx interfaceC0807Kpx, String str) {
        this.A02 = marketingMessageOptInThreadViewOnDemandBannerImplementation;
        this.A03 = interfaceC0807Kpx;
        this.A00 = interstitialTrigger;
        this.A04 = str;
        this.A01 = jzn;
    }

    @Override // X.InterfaceC0705KoI
    public void ET7(QuickPromotionDefinition quickPromotionDefinition) {
        MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation = this.A02;
        if (!marketingMessageOptInThreadViewOnDemandBannerImplementation.A03 || quickPromotionDefinition == null) {
            return;
        }
        InterfaceC0807Kpx interfaceC0807Kpx = this.A03;
        interfaceC0807Kpx.FLs(MarketingMessageOptInThreadViewOnDemandBannerImplementation.A00(this.A00, marketingMessageOptInThreadViewOnDemandBannerImplementation, interfaceC0807Kpx, quickPromotionDefinition, this.A04));
    }
}
