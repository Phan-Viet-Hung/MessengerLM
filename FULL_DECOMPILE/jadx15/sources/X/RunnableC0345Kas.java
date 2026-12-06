package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Kas, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0345Kas implements Runnable {
    public static final String __redex_internal_original_name = "MessagingTabbedSearchFragment$SearchListItemClickCallbacks$onFriendRequestAcceptFromNotification$1$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ NdI A01;

    public RunnableC0345Kas(Context context, NdI ndI) {
        this.A01 = ndI;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NdI ndI = this.A01;
        if (ndI.isAdded()) {
            5K4 r0 = ndI.A0B;
            if (r0 != null) {
                r0.A07();
            }
            NdI.A0P(ndI);
            NdI.A0A(this.A00, ndI, HqC.A0D(ndI.A1F).getString(2132023947), 0);
        }
    }
}
