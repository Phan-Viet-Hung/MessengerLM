package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBH implements Runnable {
    public static final String __redex_internal_original_name = "StatusViewerStoryThumbnailComponentKt$useStoryThumbnailCard$1$1";
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ 1xf A02;

    public NBH(2Vu r1, String str, 1xf r3) {
        this.A02 = r3;
        this.A00 = r1;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A02.element) {
            return;
        }
        NOJ.A00(this.A00, this.A01, 11);
    }
}
