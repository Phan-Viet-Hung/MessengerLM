package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaH implements Runnable {
    public static final String __redex_internal_original_name = "ChannelListServerPromotionBannerImplementation$requestShowQP$2$1";
    public final /* synthetic */ ChannelListServerPromotionBannerImplementation A00;
    public final /* synthetic */ QOq A01;

    public KaH(ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation, QOq qOq) {
        this.A00 = channelListServerPromotionBannerImplementation;
        this.A01 = qOq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QuickPromotionDefinition quickPromotionDefinitionA01;
        ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation = this.A00;
        QOq qOq = this.A01;
        if (!18n.A1L()) {
            throw 001.A0Q("Must run on UI thread!");
        }
        190.A03(116002);
        Context context = channelListServerPromotionBannerImplementation.A00;
        FbUserSession fbUserSession = channelListServerPromotionBannerImplementation.A01;
        if (qOq == null || (quickPromotionDefinitionA01 = Rky.A01(context, fbUserSession, qOq)) == null) {
            return;
        }
        channelListServerPromotionBannerImplementation.A09 = quickPromotionDefinitionA01;
        channelListServerPromotionBannerImplementation.A08 = qOq;
        channelListServerPromotionBannerImplementation.A06.FYC("cm_channel_list_server_banner", (String) null, false);
    }
}
