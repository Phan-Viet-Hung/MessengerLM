package X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZA implements Runnable {
    public static final String __redex_internal_original_name = "GroupRequestsFragment$updateAfterThreadSummaryLoaded$1";
    public final /* synthetic */ I1J A00;

    public KZA(I1J i1j) {
        this.A00 = i1j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I1J i1j = this.A00;
        Rjn rjn = i1j.A08;
        if (rjn != null) {
            ThreadKey threadKey = i1j.A0C;
            if (threadKey == null) {
                throw 001.A0P();
            }
            rjn.A02(threadKey);
        }
    }
}
