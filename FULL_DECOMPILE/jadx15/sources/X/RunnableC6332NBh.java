package X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.collect.ImmutableMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NBh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6332NBh implements Runnable {
    public static final String __redex_internal_original_name = "StatusViewerStoryThumbnailComponentKt$useStoryBucketPreview$1$1$onSuccess$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ ImmutableMap A02;
    public final /* synthetic */ 1xf A03;

    public RunnableC6332NBh(2Vu r1, ImmutableMap immutableMap, 1xf r3, long j) {
        this.A02 = immutableMap;
        this.A00 = j;
        this.A03 = r3;
        this.A01 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1xf r6 = this.A03;
        long j = this.A00;
        2Vu r5 = this.A01;
        ImmutableMap immutableMap = this.A02;
        MontageBucketPreview montageBucketPreview = immutableMap != null ? (MontageBucketPreview) immutableMap.get(Long.valueOf(j)) : null;
        if (r6.element || montageBucketPreview == null) {
            return;
        }
        C2381Lb4 c2381Lb4 = new C2381Lb4();
        c2381Lb4.A00 = j;
        c2381Lb4.A01 = montageBucketPreview;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5.A04(C6611NOi.A03(c2381Lb4, 123));
    }
}
