package X;

import android.speech.SpeechRecognizer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N97 implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$cancel$1";
    public final /* synthetic */ C5043Mfu A00;

    public N97(C5043Mfu c5043Mfu) {
        this.A00 = c5043Mfu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5043Mfu c5043Mfu = this.A00;
        c5043Mfu.A08 = false;
        SpeechRecognizer speechRecognizer = c5043Mfu.A03;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
    }
}
