package X;

import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8W implements Runnable {
    public static final String __redex_internal_original_name = "AiBotThreadNullStateCreator$createSimpleLayout$1";
    public final /* synthetic */ AiBotThreadNullStateCreator A00;

    public N8W(AiBotThreadNullStateCreator aiBotThreadNullStateCreator) {
        this.A00 = aiBotThreadNullStateCreator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A0R.AmZ(FocusTextEvent.A04);
    }
}
