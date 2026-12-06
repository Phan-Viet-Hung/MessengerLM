package X;

import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8F implements Runnable {
    public static final String __redex_internal_original_name = "AiBotThreadViewManagerV2$showKeyboard$1";
    public final /* synthetic */ C5985Mym A00;

    public N8F(C5985Mym c5985Mym) {
        this.A00 = c5985Mym;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5985Mym c5985Mym = this.A00;
        int i = C5985Mym.A0l;
        c5985Mym.A0O.AmZ(FocusTextEvent.A04);
    }
}
