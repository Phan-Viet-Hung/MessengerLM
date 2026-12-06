package X;

import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;

/* JADX INFO: renamed from: X.Kbs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0371Kbs implements Runnable {
    public static final String __redex_internal_original_name = "OpenRepliesDeeplinkOrcaEventHandler$onMessageListDataRendered$showRunnable$1";
    public final /* synthetic */ KWZ A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public RunnableC0371Kbs(KWZ kwz, String str, String str2) {
        this.A00 = kwz;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            KWZ kwz = this.A00;
            MessageRepliesBottomSheetFragment.A07(kwz.A00.DCY(), this.A02, this.A01, null, null, null, null, kwz.A02, -1, 188);
        } catch (IllegalStateException unused) {
        }
    }
}
