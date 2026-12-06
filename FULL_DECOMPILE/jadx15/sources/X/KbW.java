package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbW implements Runnable {
    public static final String __redex_internal_original_name = "ChannelListServerPromotionBannerImplementation$requestShowQP$2";
    public final /* synthetic */ 1Cz A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ ChannelListServerPromotionBannerImplementation A02;

    public KbW(1Cz r1, 19I r2, ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation) {
        this.A02 = channelListServerPromotionBannerImplementation;
        this.A00 = r1;
        this.A01 = r2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation = this.A02;
        FbUserSession fbUserSession = channelListServerPromotionBannerImplementation.A01;
        InterstitialTrigger interstitialTrigger = channelListServerPromotionBannerImplementation.A03;
        if (interstitialTrigger == null) {
            csz.A0x("interstitialTrigger");
            throw 0S4.createAndThrow();
        }
        4Vi r2 = (4Vi) 19I.A0F(this.A01);
        csz.A0n(fbUserSession);
        csz.A0f(r2);
        19H.A02(98404);
        if (18n.A1L()) {
            throw 001.A0Q("Must be ran on a non-UI thread!");
        }
        QOq qOqA0T = r2.A0T(fbUserSession, interstitialTrigger);
        this.A00.A05(new KaH(channelListServerPromotionBannerImplementation, (qOqA0T == null || !(qOqA0T instanceof J8v)) ? null : qOqA0T));
    }
}
