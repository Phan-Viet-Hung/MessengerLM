package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N98 implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$restart$1";
    public final /* synthetic */ C5043Mfu A00;

    public N98(C5043Mfu c5043Mfu) {
        this.A00 = c5043Mfu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5043Mfu c5043Mfu = this.A00;
        c5043Mfu.A02.post(new N97(c5043Mfu));
        c5043Mfu.A00++;
        C5043Mfu.A00(c5043Mfu);
    }
}
