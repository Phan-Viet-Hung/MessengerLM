package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl8 extends Vuw implements Function0 {
    public final /* synthetic */ List $competingPreviewItems;
    public final /* synthetic */ boolean $includePosts;
    public final /* synthetic */ boolean $includeReels;
    public final /* synthetic */ int $loadGeneration;
    public final /* synthetic */ int $maximumItemCount = 9;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ HtJ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl8(ThreadKey threadKey, HtJ htJ, List list, int i, boolean z, boolean z2) {
        super(0);
        this.this$0 = htJ;
        this.$threadKey = threadKey;
        this.$includePosts = z;
        this.$includeReels = z2;
        this.$competingPreviewItems = list;
        this.$loadGeneration = i;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        HtJ htJ = this.this$0;
        SettableFuture settableFutureA03 = 7FG.A03((7FG) 19I.A0F(htJ.A0A), 2, this.$threadKey.A01, -1L, false);
        boolean z = this.$includePosts;
        boolean z2 = this.$includeReels;
        1JE.A0G(new KYR(htJ, this.$competingPreviewItems, this.$loadGeneration, this.$maximumItemCount, false, z, z2, true, true), settableFutureA03, 7Bs.A12(htJ.A0B));
        return Unit.INSTANCE;
    }
}
