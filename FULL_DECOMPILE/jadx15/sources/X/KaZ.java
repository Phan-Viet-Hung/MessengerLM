package X;

import com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner.MarketplaceThreadBanner;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaZ implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceThreadBanner$onPrimaryDataChanged$6";
    public final /* synthetic */ MarketplaceThreadBanner A00;
    public final /* synthetic */ InterfaceC0807Kpx A01;

    public KaZ(MarketplaceThreadBanner marketplaceThreadBanner, InterfaceC0807Kpx interfaceC0807Kpx) {
        this.A00 = marketplaceThreadBanner;
        this.A01 = interfaceC0807Kpx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MarketplaceThreadBanner marketplaceThreadBanner = this.A00;
        if (marketplaceThreadBanner.A04) {
            return;
        }
        0sS.A0F("MarketplaceBannerObserver", "Thread query callback not received within timeout, hiding banner");
        marketplaceThreadBanner.A04 = true;
        marketplaceThreadBanner.A05 = true;
        this.A01.DqW();
    }
}
