package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner.MarketplaceThreadBanner;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYV implements 655 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MarketplaceThreadBanner A01;
    public final /* synthetic */ InterfaceC0807Kpx A02;
    public final /* synthetic */ 7Vg A03;

    public KYV(Context context, MarketplaceThreadBanner marketplaceThreadBanner, InterfaceC0807Kpx interfaceC0807Kpx, 7Vg r4) {
        this.A01 = marketplaceThreadBanner;
        this.A00 = context;
        this.A03 = r4;
        this.A02 = interfaceC0807Kpx;
    }

    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void onSuccess(63B r6) {
        InterfaceC1137KvI interfaceC1137KvICEO;
        if (r6 != null) {
            MarketplaceThreadBanner marketplaceThreadBanner = this.A01;
            InterfaceC1138KvJ interfaceC1138KvJ = (InterfaceC1138KvJ) r6.Cue();
            37K r0 = (interfaceC1138KvJ == null || (interfaceC1137KvICEO = interfaceC1138KvJ.CEO()) == null) ? null : interfaceC1137KvICEO.AMp();
            marketplaceThreadBanner.A00 = r0;
            if (r0 != null) {
                JTH jth = (JTH) 18k.A0q(marketplaceThreadBanner.A0B);
                FbUserSession fbUserSession = marketplaceThreadBanner.A08;
                Context context = this.A00;
                37K r1 = marketplaceThreadBanner.A00;
                csz.A0p(r1);
                ((7jA) 19I.A0F(jth.A0B)).A01(context, fbUserSession, r1);
                ((9Rx) 19I.A0F(jth.A0G)).FkI(r1);
                ((9Rx) 19I.A0F(jth.A0U)).FkI(r1);
                37K r2 = r1.A0c();
                if (r2 != null) {
                    String strA0V = r2.A0V();
                    ((Htu) 19I.A0F(jth.A0G)).A03 = strA0V;
                    ((Htu) 19I.A0F(jth.A0H)).A03 = strA0V;
                    ((Htu) 19I.A0F(jth.A0U)).A03 = strA0V;
                    ((7iq) 19I.A0F(jth.A0P)).A02 = strA0V;
                    ((7ir) 19I.A0F(jth.A0O)).A02 = strA0V;
                }
            }
        }
        MarketplaceThreadBanner marketplaceThreadBanner2 = this.A01;
        marketplaceThreadBanner2.A04 = true;
        MarketplaceThreadBanner.A00(this.A00, marketplaceThreadBanner2.A08, marketplaceThreadBanner2, this.A02, this.A03);
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        0sS.A0I("MarketplaceBannerObserver", "msg onFailure: ", th);
        MarketplaceThreadBanner marketplaceThreadBanner = this.A01;
        marketplaceThreadBanner.A04 = true;
        marketplaceThreadBanner.A05 = true;
        this.A02.DqW();
    }
}
