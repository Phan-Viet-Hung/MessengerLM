package X;

import com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* JADX INFO: renamed from: X.KVk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0210KVk implements InterfaceC0705KoI {
    public final /* synthetic */ ThreadViewOnDemandBannerImplementation A00;
    public final /* synthetic */ InterfaceC0807Kpx A01;
    public final /* synthetic */ 5k2 A02;

    public C0210KVk(ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation, InterfaceC0807Kpx interfaceC0807Kpx, 5k2 r3) {
        this.A00 = threadViewOnDemandBannerImplementation;
        this.A02 = r3;
        this.A01 = interfaceC0807Kpx;
    }

    @Override // X.InterfaceC0705KoI
    public void ET7(QuickPromotionDefinition quickPromotionDefinition) {
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A00;
        if (threadViewOnDemandBannerImplementation.A01 && quickPromotionDefinition != null && 18k.A1Y(this.A02, 36316362259442078L)) {
            InterfaceC0807Kpx interfaceC0807Kpx = this.A01;
            interfaceC0807Kpx.FLs(ThreadViewOnDemandBannerImplementation.A00(threadViewOnDemandBannerImplementation, interfaceC0807Kpx, quickPromotionDefinition));
        }
    }
}
