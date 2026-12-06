package X;

import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8Y implements Runnable {
    public static final String __redex_internal_original_name = "BaseNullStateCreator$onRaiseKeyboard$1";
    public final /* synthetic */ AlP A00;

    public N8Y(AlP alP) {
        this.A00 = alP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A07.AmZ(FocusTextEvent.A04);
    }
}
