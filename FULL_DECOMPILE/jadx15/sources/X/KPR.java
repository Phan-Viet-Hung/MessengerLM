package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.events.plugins.qp.communitymessaging.CommunityEventBanner;
import com.facebook.messaging.events.plugins.qp.publicchats.EventBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threadview.repliestopbanner.RepliesTopBannerImplementation;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPR implements Hlt {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KPR(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public final void onDismiss() {
        FbUserSession fbUserSession;
        K3q k3qA0k;
        CommunityMessagingLoggerModel communityMessagingLoggerModelA00;
        ThreadKey threadKey;
        switch (this.$t) {
            case 0:
                List list = (List) this.A00;
                K53.A03(list);
                CommunityEventBanner communityEventBanner = (CommunityEventBanner) this.A01;
                fbUserSession = communityEventBanner.A03;
                ThreadSummary threadSummary = communityEventBanner.A07;
                Context context = communityEventBanner.A00;
                csz.A0n(fbUserSession);
                csz.A0g(context);
                k3qA0k = Fv7.A0k();
                communityMessagingLoggerModelA00 = K53.A00(threadSummary, "events_qp_dismiss_click", list);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                EventBanner eventBanner = (EventBanner) this.A01;
                List<IpT> list2 = (List) this.A00;
                if (2mY.A09(eventBanner.A02)) {
                    19I.A0H(eventBanner.A06);
                    FbUserSession fbUserSession2 = eventBanner.A04;
                    ThreadSummary threadSummary2 = eventBanner.A02;
                    Biv.A04(fbUserSession2, (threadSummary2 == null || (threadKey = threadSummary2.A0e) == null) ? null : 4HW.A0p(threadKey), 24, 17);
                    for (IpT ipT : list2) {
                        5jn r4 = 19I.A0B(eventBanner.A07);
                        r4.FOt(396.A07(1FI.A1J, String.valueOf(ipT.A00)), EventBanner.A00(ipT, eventBanner));
                        r4.commit();
                    }
                    return;
                }
                K53.A03(list2);
                fbUserSession = eventBanner.A04;
                ThreadSummary threadSummary3 = eventBanner.A02;
                Context context2 = eventBanner.A03;
                csz.A0n(fbUserSession);
                csz.A0g(context2);
                k3qA0k = Fv7.A0k();
                communityMessagingLoggerModelA00 = K53.A00(threadSummary3, "events_qp_dismiss_click", list2);
                break;
                break;
            default:
                String str = BqJ.A00;
                RepliesTopBannerImplementation repliesTopBannerImplementation = (RepliesTopBannerImplementation) this.A01;
                BqJ.A00(C9C.A0Y, repliesTopBannerImplementation.A02, 4HW.A0q(repliesTopBannerImplementation.A03), (java.util.Map) null, 429, 1, 16);
                repliesTopBannerImplementation.A00 = true;
                InterfaceC0807Kpx.A00(this.A00);
                18l.A1M(18m.A0K().edit(), 1FI.A0U, true);
                return;
        }
        k3qA0k.A03(fbUserSession, communityMessagingLoggerModelA00);
    }
}
