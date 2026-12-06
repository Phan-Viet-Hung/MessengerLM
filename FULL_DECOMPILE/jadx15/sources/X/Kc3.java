package X;

import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc3 implements Runnable {
    public static final String __redex_internal_original_name = "ProactiveWarningThreadViewBanner$BusEventSubscriber$onDataLoaded$1";
    public final /* synthetic */ KGK A00;
    public final /* synthetic */ KGN A01;
    public final /* synthetic */ ProactiveWarningThreadViewBanner A02;

    public Kc3(KGK kgk, KGN kgn, ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner) {
        this.A02 = proactiveWarningThreadViewBanner;
        this.A00 = kgk;
        this.A01 = kgn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA00;
        QuickPromotionDefinition.ImageParameters imageParameters;
        ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A02;
        KGK kgk = this.A00;
        KGN kgn = this.A01;
        ThreadSummary threadSummary = kgn.A00;
        InterfaceC0807Kpx interfaceC0807Kpx = kgn.A01;
        if (csz.areEqual(kgk.A01, threadSummary.A0e)) {
            ProactiveWarningInfo proactiveWarningInfo = kgk.A00;
            if (proactiveWarningInfo.A00 == 0) {
                Hqg hqgA00 = Hqg.A00(threadSummary, proactiveWarningThreadViewBanner, interfaceC0807Kpx, 33);
                2nh.A06(interfaceC0807Kpx, "updateHandler");
                String str = proactiveWarningInfo.A08;
                String str2 = proactiveWarningInfo.A07;
                QuickPromotionDefinition quickPromotionDefinition = proactiveWarningInfo.A01;
                if (quickPromotionDefinition == null || (imageParameters = quickPromotionDefinition.imageParams) == null || (strA00 = imageParameters.uri) == null) {
                    strA00 = ANQ.A00(880);
                }
                String str3 = proactiveWarningInfo.A06;
                H5v h5v = str3 == null ? null : new H5v(new KAW(14, hqgA00, threadSummary, proactiveWarningInfo, proactiveWarningThreadViewBanner), JDv.A03, str3);
                String str4 = proactiveWarningInfo.A04;
                7lB r9 = new 7lB(interfaceC0807Kpx, new KPT(proactiveWarningInfo, threadSummary, proactiveWarningThreadViewBanner, hqgA00), h5v, str4 == null ? null : new H5v(new KAW(15, hqgA00, threadSummary, proactiveWarningInfo, proactiveWarningThreadViewBanner), JDv.A03, str4), (Boolean) null, (Boolean) null, (Integer) null, str2, strA00, str, (Function0) null);
                ((BwS) 19I.A0F(proactiveWarningThreadViewBanner.A09)).A05(proactiveWarningThreadViewBanner.A06, threadSummary, AOv.A0H, proactiveWarningInfo.A02);
                interfaceC0807Kpx.FLs(r9);
                B9U b9u = proactiveWarningThreadViewBanner.A02;
                if (b9u != null) {
                    b9u.A02();
                }
                proactiveWarningThreadViewBanner.A0I = true;
            }
        }
    }
}
