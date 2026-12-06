package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N99 implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$startListeningInternal$1";
    public final /* synthetic */ C5043Mfu A00;

    public N99(C5043Mfu c5043Mfu) {
        this.A00 = c5043Mfu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MZX mzx = this.A00.A04;
        if (mzx != null) {
            mzx.A00();
        }
    }
}
