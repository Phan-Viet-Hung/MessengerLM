package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N85 implements Runnable {
    public static final String __redex_internal_original_name = "FDSContextMenu$present$contentView$1";
    public final /* synthetic */ MY5 A00;

    public N85(MY5 my5) {
        this.A00 = my5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MY5 my5 = this.A00;
        C4839McW c4839McW = my5.A02;
        if (c4839McW != null) {
            my5.A02 = null;
            c4839McW.A00();
        }
    }
}
