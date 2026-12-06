package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.nativepagereply.plugins.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPU implements Hlt {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public KPU(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    public final void onDismiss() {
        if (3 - this.$t != 0) {
            RpL rpL = (RpL) this.A00;
            rpL.A07((java.util.Map) null);
            if (RpL.A03(rpL.A0C._dismissAction)) {
                InterfaceC0807Kpx interfaceC0807Kpx = (InterfaceC0807Kpx) this.A01;
                rpL.A04();
                interfaceC0807Kpx.DqW();
                return;
            }
            return;
        }
        BusinessInboxOrdersUpsellBanner businessInboxOrdersUpsellBanner = (BusinessInboxOrdersUpsellBanner) this.A02;
        19I.A0H(businessInboxOrdersUpsellBanner.A02);
        FbUserSession fbUserSession = businessInboxOrdersUpsellBanner.A01;
        ThreadKey threadKey = (ThreadKey) this.A01;
        long j = threadKey.A05;
        long j2 = threadKey.A02;
        AdsConversionsQPData adsConversionsQPData = (AdsConversionsQPData) this.A00;
        String str = adsConversionsQPData.A09;
        0K2 r4 = 18l.A0G(fbUserSession).A5Z("smart_suggestion_dismiss");
        if (r4.isSampled()) {
            r4.A7o(JH3.A02, "suggestion_type");
            r4.A8Y("page_or_business_id", Long.valueOf(j));
            Fv6.A19(r4, j2);
            if (str == null) {
                str = "";
            }
            r4.A9w("request_id", str);
            r4.A9w("channel", "MESSENGER");
            r4.EAs();
        }
        BusinessInboxOrdersUpsellBanner.A00(threadKey, adsConversionsQPData, businessInboxOrdersUpsellBanner);
    }
}
