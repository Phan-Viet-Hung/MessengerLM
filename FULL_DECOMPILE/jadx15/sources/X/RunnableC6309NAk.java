package X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.NAk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6309NAk implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$processResults$1";
    public final /* synthetic */ C5043Mfu A00;
    public final /* synthetic */ String A01;

    public RunnableC6309NAk(C5043Mfu c5043Mfu, String str) {
        this.A00 = c5043Mfu;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4708MaK c4708MaK;
        MZX mzx = this.A00.A04;
        if (mzx != null) {
            String str = this.A01;
            csz.A0n(str);
            C5233MkC c5233MkC = mzx.A00;
            WeakReference weakReference = c5233MkC.A0C;
            if (weakReference != null && (c4708MaK = (C4708MaK) weakReference.get()) != null) {
                c4708MaK.A00(str);
            }
            c5233MkC.A0B = str;
            c5233MkC.A03();
        }
    }
}
