package X;

import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;

/* JADX INFO: renamed from: X.KZh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0308KZh implements Runnable {
    public static final String __redex_internal_original_name = "SharedMediaTabContentImplementation$registerGroupGalleryReturn$1$1";
    public final /* synthetic */ SharedMediaTabContentImplementation A00;

    public RunnableC0308KZh(SharedMediaTabContentImplementation sharedMediaTabContentImplementation) {
        this.A00 = sharedMediaTabContentImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedMediaTabContentImplementation sharedMediaTabContentImplementation = this.A00;
        Iqn iqn = sharedMediaTabContentImplementation.A0N;
        if (iqn != null) {
            SharedMediaTabContentImplementation.A06(sharedMediaTabContentImplementation, K54.A04(iqn));
        }
    }
}
