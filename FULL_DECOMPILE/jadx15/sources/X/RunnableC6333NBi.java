package X;

import com.facebook.messaging.montage.model.MontageCard;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NBi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6333NBi implements Runnable {
    public static final String __redex_internal_original_name = "StatusViewerStoryThumbnailComponentKt$useStoryThumbnailCard$1$resolve$1";
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ MontageCard A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ 1xf A03;

    public RunnableC6333NBi(2Vu r1, MontageCard montageCard, String str, 1xf r4) {
        this.A03 = r4;
        this.A02 = str;
        this.A01 = montageCard;
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A03.element) {
            return;
        }
        String str = this.A02;
        MontageCard montageCard = this.A01;
        C2360Laj c2360Laj = new C2360Laj();
        c2360Laj.A00 = montageCard;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2382Lb5 c2382Lb5 = new C2382Lb5();
        c2382Lb5.A01 = str;
        c2382Lb5.A00 = c2360Laj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00.A04(C6611NOi.A03(c2382Lb5, 124));
    }
}
