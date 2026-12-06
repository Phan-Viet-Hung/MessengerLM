package X;

import com.facebook.messaging.groups.plugins.core.threadsettingssecondarydata.mdcoreshowmemberrequestsdata.MDCoreShowMemberRequestsDataImplementation;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZ7 implements Runnable {
    public static final String __redex_internal_original_name = "MDCoreShowMemberRequestsDataImplementation$onSubscribe$criticalPathTask$1";
    public final /* synthetic */ MDCoreShowMemberRequestsDataImplementation A00;

    public KZ7(MDCoreShowMemberRequestsDataImplementation mDCoreShowMemberRequestsDataImplementation) {
        this.A00 = mDCoreShowMemberRequestsDataImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MDCoreShowMemberRequestsDataImplementation mDCoreShowMemberRequestsDataImplementation = this.A00;
        5Jf r0 = (5Jf) mDCoreShowMemberRequestsDataImplementation.A07.getAndSet(1G9.A04(1YC.A01(19I.A0G(mDCoreShowMemberRequestsDataImplementation.A01)), new Hth(mDCoreShowMemberRequestsDataImplementation, (5Bx) null, 85), 1EX.A08()));
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
    }
}
