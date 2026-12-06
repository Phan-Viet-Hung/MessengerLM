package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbX implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewOnDemandBannerImplementation$triggerHandler$1$1";
    public final /* synthetic */ InterstitialTrigger A00;
    public final /* synthetic */ ThreadViewOnDemandBannerImplementation A01;
    public final /* synthetic */ java.util.Map A02;

    public KbX(InterstitialTrigger interstitialTrigger, ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation, java.util.Map map) {
        this.A01 = threadViewOnDemandBannerImplementation;
        this.A02 = map;
        this.A00 = interstitialTrigger;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    @Override // java.lang.Runnable
    public final void run() {
        String strA0j;
        Long lA0e;
        String strValueOf;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A01;
        FbUserSession fbUserSession = threadViewOnDemandBannerImplementation.A03;
        InterstitialTrigger interstitialTrigger = this.A00;
        19I.A06(threadViewOnDemandBannerImplementation.A04).A00();
        InterfaceC0807Kpx interfaceC0807Kpx = ThreadViewOnDemandBannerImplementation.A0E;
        if (interfaceC0807Kpx != null) {
            ThreadSummary threadSummary2 = ThreadViewOnDemandBannerImplementation.A0D;
            Long lA0q = null;
            if (threadSummary2 == null || (threadKey2 = threadSummary2.A0c) == null) {
                strA0j = null;
                if (threadSummary2 == null) {
                    lA0e = null;
                }
                strValueOf = String.valueOf(lA0e);
                if (K5C.A02(strValueOf)) {
                    strValueOf = null;
                }
                threadSummary = ThreadViewOnDemandBannerImplementation.A0D;
                if (threadSummary != null && (threadKey = threadSummary.A0e) != null) {
                    lA0q = 4HW.A0q(threadKey);
                }
                C0209KVj c0209KVj = new C0209KVj(strA0j, strValueOf, String.valueOf(lA0q));
                OnDemandControllerManager.A02(interstitialTrigger, c0209KVj, (OnDemandControllerManager) 1DJ.A06(fbUserSession, 164620), new C0211KVl(fbUserSession, threadViewOnDemandBannerImplementation, ThreadViewOnDemandBannerImplementation.A0D, interfaceC0807Kpx, c0209KVj), 2Fj.A07);
            }
            strA0j = 18m.A0j(threadKey2);
            lA0e = HqA.A0e(threadSummary2);
            strValueOf = String.valueOf(lA0e);
            if (K5C.A02(strValueOf)) {
                strValueOf = null;
            }
            threadSummary = ThreadViewOnDemandBannerImplementation.A0D;
            if (threadSummary != null) {
                lA0q = 4HW.A0q(threadKey);
            }
            C0209KVj c0209KVj2 = new C0209KVj(strA0j, strValueOf, String.valueOf(lA0q));
            OnDemandControllerManager.A02(interstitialTrigger, c0209KVj2, (OnDemandControllerManager) 1DJ.A06(fbUserSession, 164620), new C0211KVl(fbUserSession, threadViewOnDemandBannerImplementation, ThreadViewOnDemandBannerImplementation.A0D, interfaceC0807Kpx, c0209KVj2), 2Fj.A07);
        }
    }
}
