package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlC extends Vuw implements Function0 {
    public final /* synthetic */ boolean $includePosts;
    public final /* synthetic */ boolean $includeReels;
    public final /* synthetic */ boolean $isCoordinatedE2eeLoad;
    public final /* synthetic */ boolean $isOpenThread;
    public final /* synthetic */ int $loadGeneration;
    public final /* synthetic */ cwA $receiverFetchExecutor;
    public final /* synthetic */ List $receiverFetchRequests;
    public final /* synthetic */ List $resolvedPreviewItems;
    public final /* synthetic */ HtJ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlC(cwA cwa, HtJ htJ, List list, List list2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.this$0 = htJ;
        this.$loadGeneration = i;
        this.$resolvedPreviewItems = list;
        this.$isOpenThread = z;
        this.$isCoordinatedE2eeLoad = z2;
        this.$includePosts = z3;
        this.$includeReels = z4;
        this.$receiverFetchRequests = list2;
        this.$receiverFetchExecutor = cwa;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        HtJ.A07(this.this$0, this.$resolvedPreviewItems, this.$loadGeneration, false);
        if (!this.$isOpenThread) {
            7Bs.A12(this.this$0.A0B).execute(new RunnableC0379Kca(this.$receiverFetchExecutor, this.this$0, this.$receiverFetchRequests, this.$loadGeneration));
        }
        if (this.$isCoordinatedE2eeLoad) {
            HtJ.A05(this.this$0, this.$loadGeneration, this.$includePosts, this.$includeReels);
        }
        return Unit.INSTANCE;
    }
}
