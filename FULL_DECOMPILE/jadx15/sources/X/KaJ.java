package X;

import com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation;
import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaJ implements Runnable {
    public static final String __redex_internal_original_name = "InsightsDashboardEntryPointItemSupplierImplementation$fetchPendingReportedFlaggedCount$1$1$onSuccess$1";
    public final /* synthetic */ InsightsDashboardEntryPointItemSupplierImplementation A00;
    public final /* synthetic */ Integer A01;

    public KaJ(InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation, Integer num) {
        this.A00 = insightsDashboardEntryPointItemSupplierImplementation;
        this.A01 = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation = this.A00;
        AtomicReference atomicReference = insightsDashboardEntryPointItemSupplierImplementation.A07;
        Ipz ipz = (Ipz) atomicReference.get();
        int i = ipz != null ? ipz.A00 : 0;
        int iIntValue = this.A01.intValue();
        Ipz ipz2 = new Ipz();
        ipz2.A00 = i;
        ipz2.A01 = iIntValue;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (1HD.A00(atomicReference, atomicReference.get(), ipz2)) {
            insightsDashboardEntryPointItemSupplierImplementation.A05.A00("COMMUNITY_INSIGHTS_ENTRY_POINT", "onSubscribe");
        }
    }
}
