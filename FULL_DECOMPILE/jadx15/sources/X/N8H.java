package X;

import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8H implements Runnable {
    public static final String __redex_internal_original_name = "BizAiAgentThreadViewManager$showKeyboard$1";
    public final /* synthetic */ C5984Myl A00;

    public N8H(C5984Myl c5984Myl) {
        this.A00 = c5984Myl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5984Myl c5984Myl = this.A00;
        int i = C5984Myl.A0a;
        c5984Myl.A0I.AmZ(FocusTextEvent.A04);
    }
}
