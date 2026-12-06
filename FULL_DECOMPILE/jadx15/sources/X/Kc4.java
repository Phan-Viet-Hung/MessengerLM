package X;

import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc4 implements Runnable {
    public static final String __redex_internal_original_name = "OpenRepliesOnLoadEventHandler$onMessageListDataRendered$showRunnable$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0225KWb A01;
    public final /* synthetic */ String A02;

    public Kc4(C0225KWb c0225KWb, String str, long j) {
        this.A01 = c0225KWb;
        this.A00 = j;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0225KWb c0225KWb = this.A01;
        LinkedHashSet linkedHashSet = C0225KWb.A07;
        0YG r3 = c0225KWb.A01.EHM();
        if (r3 != null) {
            try {
                MessageRepliesBottomSheetFragment.A07(r3, String.valueOf(this.A00), this.A02, null, null, null, null, c0225KWb.A03, -1, 188);
            } catch (IllegalStateException unused) {
            }
        }
    }
}
