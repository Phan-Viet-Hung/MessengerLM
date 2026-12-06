package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9O implements Runnable {
    public static final String __redex_internal_original_name = "ThreadEmbodimentViewHolder$1$onAttachVideoView$1$1";
    public final /* synthetic */ MYI A00;

    public N9O(MYI myi) {
        this.A00 = myi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iT7 it7 = this.A00.A02;
        it7.A05 = true;
        C5154Mht c5154Mht = it7.A02;
        if (c5154Mht != null) {
            it7.A01(c5154Mht, true);
        }
    }
}
