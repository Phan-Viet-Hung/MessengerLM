package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner.MarketplaceThreadBanner;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYU implements 655 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MarketplaceThreadBanner A01;
    public final /* synthetic */ InterfaceC0807Kpx A02;
    public final /* synthetic */ 7Vg A03;

    public KYU(Context context, MarketplaceThreadBanner marketplaceThreadBanner, InterfaceC0807Kpx interfaceC0807Kpx, 7Vg r4) {
        this.A01 = marketplaceThreadBanner;
        this.A00 = context;
        this.A03 = r4;
        this.A02 = interfaceC0807Kpx;
    }

    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void onSuccess(63B r6) {
        3EZ r2;
        ITY ityA0I;
        if (r6 != null && (r2 = (3EZ) r6.Cue()) != null && (ityA0I = r2.A0I(ITY.class, 797947075)) != null) {
            JTH jth = (JTH) 18k.A0q(this.A01.A0B);
            ((7jA) 19I.A0F(jth.A0B)).A02(ityA0I);
            ((9Rx) 19I.A0F(jth.A0U)).Fhp(ityA0I);
        }
        MarketplaceThreadBanner marketplaceThreadBanner = this.A01;
        marketplaceThreadBanner.A02 = true;
        MarketplaceThreadBanner.A00(this.A00, marketplaceThreadBanner.A08, marketplaceThreadBanner, this.A02, this.A03);
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        0sS.A0I("MarketplaceBannerObserver", "item onFailure: ", th);
        MarketplaceThreadBanner marketplaceThreadBanner = this.A01;
        marketplaceThreadBanner.A02 = true;
        marketplaceThreadBanner.A03 = true;
        FbUserSession fbUserSession = marketplaceThreadBanner.A08;
        MarketplaceThreadBanner.A00(this.A00, fbUserSession, marketplaceThreadBanner, this.A02, this.A03);
    }
}
