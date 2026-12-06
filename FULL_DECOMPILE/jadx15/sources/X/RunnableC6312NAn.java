package X;

/* JADX INFO: renamed from: X.NAn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6312NAn implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$startListeningInternal$3";
    public final /* synthetic */ C5043Mfu A00;
    public final /* synthetic */ Exception A01;

    public RunnableC6312NAn(C5043Mfu c5043Mfu, Exception exc) {
        this.A00 = c5043Mfu;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MZX mzx = this.A00.A04;
        if (mzx != null) {
            this.A01.getMessage();
            mzx.A00();
        }
    }
}
