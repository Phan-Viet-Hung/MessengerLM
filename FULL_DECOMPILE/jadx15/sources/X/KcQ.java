package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner.MarketplaceThreadBanner;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcQ implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceThreadBanner$onPrimaryDataChanged$7";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MarketplaceThreadBanner A01;
    public final /* synthetic */ InterfaceC0807Kpx A02;
    public final /* synthetic */ 7Vg A03;

    public KcQ(Context context, MarketplaceThreadBanner marketplaceThreadBanner, InterfaceC0807Kpx interfaceC0807Kpx, 7Vg r4) {
        this.A01 = marketplaceThreadBanner;
        this.A00 = context;
        this.A03 = r4;
        this.A02 = interfaceC0807Kpx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MarketplaceThreadBanner marketplaceThreadBanner = this.A01;
        if (marketplaceThreadBanner.A02) {
            return;
        }
        0sS.A0F("MarketplaceBannerObserver", "Item query callback not received within timeout, rendering with disabled CTA");
        marketplaceThreadBanner.A03 = true;
        marketplaceThreadBanner.A02 = true;
        FbUserSession fbUserSession = marketplaceThreadBanner.A08;
        MarketplaceThreadBanner.A00(this.A00, fbUserSession, marketplaceThreadBanner, this.A02, this.A03);
    }
}
